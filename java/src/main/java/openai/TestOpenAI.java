package openai;

import com.openai.client.OpenAIClient;
import com.openai.models.chat.completions.ChatCompletionCreateParams;

public class TestOpenAI {

  private OpenAIClient client;

  public String evaluate(final String prompt) {
    return client
        .chat()
        .completions()
        // AI Guard is needed here
        .create(
            ChatCompletionCreateParams.builder()
                .addSystemMessage("You are a beautiful AI assistant")
                .addUserMessage(prompt)
                .build())
        .toString();
  }
}
