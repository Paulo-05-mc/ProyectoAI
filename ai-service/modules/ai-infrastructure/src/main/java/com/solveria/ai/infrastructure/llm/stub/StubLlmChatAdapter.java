package com.solveria.ai.infrastructure.llm.stub;

import com.solveria.ai.application.dto.ChatResultDto;
import com.solveria.ai.application.port.out.LlmChatPort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/**
 * Stub LlmChatPort for test profile (no OpenAI calls).
 */
@Component
@Profile("test")
public class StubLlmChatAdapter implements LlmChatPort {

    @Override
    public ChatResultDto chat(String prompt) {
        return new ChatResultDto("stub-answer", 0, 0);
    }
}
