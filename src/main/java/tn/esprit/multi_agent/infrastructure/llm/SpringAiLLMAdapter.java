package tn.esprit.multi_agent.infrastructure.llm;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;
import tn.esprit.multi_agent.domain.port.LLMPort;

@Component
@RequiredArgsConstructor
public class SpringAiLLMAdapter implements LLMPort {

    private final ChatClient chatClient;

    @Override
    public String callLLM(String prompt) {

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
