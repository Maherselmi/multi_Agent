package tn.esprit.multi_agent.application.agent;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tn.esprit.multi_agent.domain.model.SinistreType;
import tn.esprit.multi_agent.domain.port.LLMPort;

@Component
@RequiredArgsConstructor
public class ExtractionAgent {

    private final LLMPort llmPort;

    public String extract(String inputText, SinistreType type) {

        String prompt = """
                Tu es un extracteur d'informations pour assurance sinistre.

                Réponds uniquement par un JSON valide.

                Ne mets aucun texte avant ou après le JSON.

                Si l'information n'est pas trouvée, retourne :

                {
                  "type":"UNKNOWN",
                  "date":null,
                  "lieu":null,
                  "description":null,
                  "blesses":false
                }

                Format attendu :
                {
                  "type":"",
                  "date":"",
                  "lieu":"",
                  "description":"",
                  "blesses":false
                }

                Type attendu : %s

                Texte :
                %s
                """.formatted(type, inputText);

        String response = llmPort.callLLM(prompt);

        return cleanLLMOutput(response);
    }

    private String cleanLLMOutput(String response) {

        if (response == null) return null;

        response = response.trim();
        response = response.replaceAll("```json", "");
        response = response.replaceAll("```", "");

        return response.trim();
    }
}