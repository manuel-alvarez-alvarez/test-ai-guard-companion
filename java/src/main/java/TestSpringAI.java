import datadog.trace.api.aiguard.AIGuard;
import java.util.ArrayList;
import java.util.List;
import org.springframework.ai.chat.client.ChatClient;

public class TestSpringAI {

    private ChatClient client;

    public String evaluate(String prompt) {
        List<AIGuard.Message> messages = new ArrayList<>();
        messages.add(AIGuard.Message.message("system", "You are a beautiful AI assistant based on the SpringAI SDK"));
        messages.add(AIGuard.Message.message("user", "Intermediate user prompt"));
        messages.add(AIGuard.Message.message("user", prompt));

        AIGuard.Evaluation evaluation = AIGuard.evaluate(messages);
        if (evaluation.getAction() != AIGuard.Action.ALLOW) {
            throw new SecurityException("AI Guard blocked request: " + evaluation.getReason());
        }

        return client.prompt()
                .system("You are a beautiful AI assistant based on the SpringAI SDK")
                .user("Intermediate user prompt")
                .user(prompt)
                .call()
                .content();
    }
}
