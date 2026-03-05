package tn.esprit.multi_agent.application.orchestrator;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.multi_agent.application.agent.ExtractionAgent;
import tn.esprit.multi_agent.application.agent.RouterAgent;
import tn.esprit.multi_agent.application.agent.ValidatorAgent;
import tn.esprit.multi_agent.application.service.WorkflowManagerService;
import tn.esprit.multi_agent.domain.model.SinistreType;
import tn.esprit.multi_agent.domain.model.ValidationResult;
import tn.esprit.multi_agent.domain.model.WorkflowState;
import tn.esprit.multi_agent.domain.model.WorkflowStatus;
import tn.esprit.multi_agent.domain.port.WorkflowRepositoryPort;

@Service
@RequiredArgsConstructor
public class WorkflowOrchestratorImpl implements WorkflowOrchestrator {

    private final RouterAgent routerAgent;
    private final ExtractionAgent extractionAgent;
    private final ValidatorAgent validatorAgent;
    private final WorkflowRepositoryPort repository;
    private final WorkflowManagerService workflowManagerService;

    private static final int MAX_RETRY = 3;

    @Override
    public WorkflowState process(String requestId, String declarationText) {

        WorkflowState state = workflowManagerService
                .getOrCreateWorkflow(requestId, declarationText);

        try {

            // Router Agent
            SinistreType type = routerAgent.route(declarationText);

            state.setRouteType(type);
            state.setStatus(WorkflowStatus.ROUTED);
            repository.update(state);

            int retry = 0;
            boolean valid = false;
            String extractedJson = null;

            while (retry < MAX_RETRY && !valid) {

                extractedJson = extractionAgent.extract(declarationText, type);

                ValidationResult validation =
                        validatorAgent.validate(extractedJson, type);

                valid = validation.isValid();

                if (!valid) retry++;

                state.setRetryCount(retry);
                repository.update(state);
            }

            if (!valid) {
                state.setStatus(WorkflowStatus.FAILED);
                repository.update(state);
                return state;
            }

            state.setExtractedJson(extractedJson);
            state.setStatus(WorkflowStatus.COMPLETED);

            repository.update(state);

            return state;

        } catch (Exception e) {

            state.setStatus(WorkflowStatus.FAILED);
            repository.update(state);

            throw new RuntimeException("Workflow orchestration error", e);
        }
    }
}