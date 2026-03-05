package tn.esprit.multi_agent.Controller.DTO;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.multi_agent.application.orchestrator.WorkflowOrchestrator;
import tn.esprit.multi_agent.domain.model.WorkflowState;

@RestController
@RequestMapping("/api/sinistre")
@RequiredArgsConstructor
public class SinistreController {

    private final WorkflowOrchestrator orchestrator;

    @PostMapping("/process")
    public SinistreResponse process(
            @RequestBody SinistreRequest request) {

        WorkflowState state =
                orchestrator.process(
                        request.getRequestId(),
                        request.getDeclaration()
                );

        return SinistreResponse.builder()
                .requestId(state.getRequestId())
                .status(state.getStatus().name())
                .extractedJson(state.getExtractedJson())
                .type(state.getRouteType() != null ?
                        state.getRouteType().name() : null)
                .build();
    }
}
