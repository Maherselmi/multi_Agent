package tn.esprit.multi_agent.domain.port;

import tn.esprit.multi_agent.domain.model.WorkflowState;

import java.util.Optional;

public interface WorkflowRepositoryPort {

    WorkflowState save(WorkflowState state);

    Optional<WorkflowState> findByRequestId(String requestId);

    WorkflowState update(WorkflowState state);
}
