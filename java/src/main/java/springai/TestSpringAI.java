package springai;

import org.springframework.ai.chat.client.ChatClient;

public class TestSpringAI {

    private ChatClient client;

    public String evaluate(String prompt) {
        return client.prompt()
                .system("You are a beautiful AI assistant")
                .user(prompt)
                // AI Guard is needed here
                .call()
                .content();
    }
}
