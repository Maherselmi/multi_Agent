package tn.esprit.multi_agent.application.agent;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tn.esprit.multi_agent.domain.model.SinistreType;
import tn.esprit.multi_agent.domain.model.ValidationResult;

@Component
@RequiredArgsConstructor
public class ValidatorAgent {

    private final ObjectMapper objectMapper;

    public ValidationResult validate(String json, SinistreType expectedType) {

        try {

            JsonNode node = objectMapper.readTree(json);

            if (node.get("type") == null)
                return new ValidationResult(false, "Type manquant");

            if (!node.get("type").asText()
                    .equalsIgnoreCase(expectedType.name()))
                return new ValidationResult(false, "Type incohérent");

            return new ValidationResult(true, null);

        } catch (Exception e) {
            return new ValidationResult(false, "JSON invalide");
        }
    }
}