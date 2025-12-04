import org.springframework.ai.chat.client.ChatClient;

public class TestSpringAI {

    private ChatClient client;

    public String evaluate(String prompt) {
        return client.prompt()
                .system("You are a beautiful AI assistant based on the SpringAI SDK")
                .user("Intermediate user prompt")
                .user(prompt)
                .call()
                .content();
    }
}
