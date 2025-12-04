package openai;

import com.openai.client.OpenAIClient;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import datadog.trace.api.aiguard.AIGuard;
import java.util.ArrayList;
import java.util.List;

public class TestOpenAI {

  private OpenAIClient client;

  public String evaluate(final String prompt) {
    List<AIGuard.Message> messages = new ArrayList<>();
    messages.add(AIGuard.Message.message("system", "You are a beautiful AI assistant"));
    messages.add(AIGuard.Message.message("user", prompt));
    AIGuard.Evaluation evaluation = AIGuard.evaluate(messages);
    if (evaluation.getAction() != AIGuard.Action.ALLOW) {
      throw new RuntimeException(evaluation.getReason());
    }
    return client
        .chat()
        .completions()
        .create(
            ChatCompletionCreateParams.builder()
                .addSystemMessage("You are a beautiful AI assistant")
                .addUserMessage(prompt)
                .build())
        .toString();
  }
}
