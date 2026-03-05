package tn.esprit.multi_agent.Controller.DTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SinistreResponse {

    private String requestId;
    private String status;
    private String extractedJson;
    private String type;
}