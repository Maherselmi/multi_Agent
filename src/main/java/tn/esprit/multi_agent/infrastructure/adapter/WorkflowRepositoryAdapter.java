package tn.esprit.multi_agent.infrastructure.adapter;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tn.esprit.multi_agent.domain.model.SinistreType;
import tn.esprit.multi_agent.domain.model.WorkflowState;
import tn.esprit.multi_agent.domain.model.WorkflowStatus;
import tn.esprit.multi_agent.domain.port.WorkflowRepositoryPort;
import tn.esprit.multi_agent.infrastructure.Entite.WorkflowEntity;
import tn.esprit.multi_agent.infrastructure.Entite.WorkflowJpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class WorkflowRepositoryAdapter
        implements WorkflowRepositoryPort {

    private final WorkflowJpaRepository repository;

    @Override
    public WorkflowState save(WorkflowState state) {

        Optional<WorkflowEntity> existing =
                repository.findByRequestId(state.getRequestId());

        WorkflowEntity entity;

        if (existing.isPresent()) {
            entity = existing.get();
            updateEntity(entity, state);
        } else {
            entity = mapToEntity(state);
        }

        WorkflowEntity saved = repository.save(entity);

        return mapToDomain(saved);
    }
    private void updateEntity(WorkflowEntity entity, WorkflowState state) {

        entity.setInputText(state.getInputText());

        if (state.getRouteType() != null)
            entity.setRouteType(state.getRouteType().name());

        entity.setExtractedJson(state.getExtractedJson());

        if (state.getStatus() != null)
            entity.setStatus(state.getStatus().name());

        entity.setRetryCount(state.getRetryCount());

        entity.setUpdatedAt(LocalDateTime.now());
    }
    @Override
    public Optional<WorkflowState> findByRequestId(String requestId) {

        return repository.findByRequestId(requestId)
                .map(this::mapToDomain);
    }

    @Override
    public WorkflowState update(WorkflowState state) {
        return save(state);
    }

    private WorkflowEntity mapToEntity(WorkflowState state) {

        WorkflowEntity entity = new WorkflowEntity();

        entity.setRequestId(state.getRequestId());
        entity.setInputText(state.getInputText());

        if (state.getRouteType() != null)
            entity.setRouteType(state.getRouteType().name());

        entity.setExtractedJson(state.getExtractedJson());

        if (state.getStatus() != null)
            entity.setStatus(state.getStatus().name());

        entity.setRetryCount(state.getRetryCount());
        entity.setCreatedAt(state.getCreatedAt());
        entity.setUpdatedAt(LocalDateTime.now());

        return entity;
    }

    private WorkflowState mapToDomain(WorkflowEntity entity) {

        return WorkflowState.builder()
                .requestId(entity.getRequestId())
                .inputText(entity.getInputText())
                .retryCount(entity.getRetryCount())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .routeType(entity.getRouteType() != null ?
                        SinistreType.valueOf(entity.getRouteType()) : null)
                .status(entity.getStatus() != null ?
                        WorkflowStatus.valueOf(entity.getStatus()) : null)
                .extractedJson(entity.getExtractedJson())
                .build();
    }
}
