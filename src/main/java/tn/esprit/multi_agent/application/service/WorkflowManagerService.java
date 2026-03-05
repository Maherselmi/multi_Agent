package tn.esprit.multi_agent.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.multi_agent.domain.model.WorkflowState;
import tn.esprit.multi_agent.domain.model.WorkflowStatus;
import tn.esprit.multi_agent.domain.port.WorkflowRepositoryPort;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class WorkflowManagerService {

    private final WorkflowRepositoryPort repository;

    public WorkflowState getOrCreateWorkflow(String requestId,
                                             String inputText) {

        return repository.findByRequestId(requestId)
                .orElseGet(() -> WorkflowState.builder()
                        .requestId(requestId)
                        .inputText(inputText)
                        .status(WorkflowStatus.RECEIVED)
                        .retryCount(0)
                        .createdAt(LocalDateTime.now())
                        .build());
    }
}
