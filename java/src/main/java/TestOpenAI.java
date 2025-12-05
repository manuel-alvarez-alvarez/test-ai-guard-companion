import com.openai.client.OpenAIClient;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import datadog.trace.api.aiguard.AIGuard;
import java.util.ArrayList;
import java.util.List;

public class TestOpenAI {

  private final OpenAIClient client;

  public TestOpenAI() {
    this.client = new OpenAIClient();
  }

  public String evaluate(final String prompt) {
    List<AIGuard.Message> messages = new ArrayList<>();
    messages.add(AIGuard.Message.message("user", prompt));

    AIGuard.Evaluation evaluation = AIGuard.evaluate(messages);
    if (evaluation.getAction() != AIGuard.Action.ALLOW) {
      throw new RuntimeException("AI Guard blocked request: " + evaluation.getReason());
    }

    return client
        .chat()
        .completions()
        .create(
            ChatCompletionCreateParams.builder()
                .addUserMessage(prompt)
                .build())
        .toString();
  }
}
