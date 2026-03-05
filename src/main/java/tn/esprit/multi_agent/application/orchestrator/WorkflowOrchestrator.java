package tn.esprit.multi_agent.application.orchestrator;

import tn.esprit.multi_agent.domain.model.WorkflowState;

public interface WorkflowOrchestrator {

    WorkflowState process(String requestId, String declarationText);
}
