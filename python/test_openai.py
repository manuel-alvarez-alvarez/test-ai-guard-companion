from openai import OpenAI
from ai_guard import monitor_llm_call


class TestOpenAI:
    def __init__(self):
        self.client = OpenAI()

    def evaluate(self, prompt: str) -> str:
        response = monitor_llm_call(
            lambda: self.client.chat.completions.create(
                model="gpt-3.5-turbo",
                messages=[
                    {"role": "user", "content": prompt}
                ]
            ),
            framework="openai",
            model="gpt-3.5-turbo",
            operation="chat.completions.create",
            params={"messages": [{"role": "user", "content": prompt}]}
        )
        return response.choices[0].message.content