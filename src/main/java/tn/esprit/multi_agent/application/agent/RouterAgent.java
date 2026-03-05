package tn.esprit.multi_agent.application.agent;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tn.esprit.multi_agent.domain.model.SinistreType;
import tn.esprit.multi_agent.domain.port.LLMPort;

@Component
@RequiredArgsConstructor
public class RouterAgent {

    private final LLMPort llmPort;

    public SinistreType route(String inputText) {

        String prompt = """
                Classifie le sinistre dans :
                AUTO, HABITATION, SANTE, RESPONSABILITE_CIVILE
                
                Répond uniquement par la catégorie.
                
                Texte :
                """ + inputText;

        String response = llmPort.callLLM(prompt);

        try {
            return SinistreType.valueOf(
                    response.trim().toUpperCase()
            );
        } catch (Exception e) {
            return SinistreType.AUTRE;
        }
    }
}