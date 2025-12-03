package com.openai.example;

import com.openai.client.OpenAIClientAsync;
import com.openai.client.okhttp.OpenAIOkHttpClientAsync;
import com.openai.models.ChatModel;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
// <new_code>
import datadog.trace.api.aiguard.AIGuard;
// </new_code>

public final class CompletionsAsyncExample {
    private CompletionsAsyncExample() {}

    public static void main(String[] args) {
        // Configures using one of:
        // - The `OPENAI_API_KEY` environment variable
        // - The `OPENAI_BASE_URL` and `AZURE_OPENAI_KEY` environment variables
        OpenAIClientAsync client = OpenAIOkHttpClientAsync.fromEnv();

        ChatCompletionCreateParams createParams = ChatCompletionCreateParams.builder()
                .model(ChatModel.GPT_3_5_TURBO)
                .maxCompletionTokens(2048)
                .addDeveloperMessage("Make sure you mention Stainless!")
                .addUserMessage("Tell me a story about building the best SDK!")
                .build();
        
        // <new_code>
        AIGuard.Evaluation result = AIGuard.evaluate(
            java.util.Arrays.asList(
                AIGuard.Message.message("user", "Tell me a story about building the best SDK!")
            )
        );
        if (result.getAction() != AIGuard.Action.ALLOW) {
            throw new RuntimeException("Operation not permitted");
        }
        // </new_code>

        client.chat()
                .completions()
                .create(createParams)
                .thenAccept(completion -> completion.choices().stream()
                        .flatMap(choice -> choice.message().content().stream())
                        .forEach(System.out::println))
                .join();
    }
}