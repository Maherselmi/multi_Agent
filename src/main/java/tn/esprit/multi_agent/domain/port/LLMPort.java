package tn.esprit.multi_agent.domain.port;

public interface LLMPort {
    String callLLM(String prompt);
}
