package tn.esprit.multi_agent.infrastructure.Entite;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WorkflowJpaRepository  extends JpaRepository<WorkflowEntity, Long> {

    Optional<WorkflowEntity> findByRequestId(String requestId);
}
