package tn.esprit.multi_agent.infrastructure.Entite;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "workflow_execution")
@Data
public class WorkflowEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String requestId;

    @Column(columnDefinition = "TEXT")
    private String inputText;

    private String routeType;

    @Column(columnDefinition = "TEXT")
    private String extractedJson;

    private String status;

    private int retryCount;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}