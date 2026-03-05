package tn.esprit.multi_agent.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ValidationResult {

    private boolean valid;
    private String errorMessage;
}
