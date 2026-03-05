package tn.esprit.multi_agent.domain.model;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkflowState {
    private Long id;
    private String requestId;
    private String inputText;
    private SinistreType routeType;
    private String extractedJson;
    private WorkflowStatus status;
    private int retryCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
