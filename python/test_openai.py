from ddtrace.appsec.ai_guard import Message, new_ai_guard_client
from openai import OpenAI


class TestOpenAI:
    def __init__(self):
        self.ai_guard = new_ai_guard_client()
        self.client = OpenAI()

    def evaluate(self, prompt: str) -> str:
        ai_guard_messages = [
            Message(role="user", content=prompt)
        ]
        evaluation = self.ai_guard.evaluate(ai_guard_messages)
        if evaluation["action"] != "ALLOW":
            raise Exception(f"AI Guard blocked request: {evaluation['reason']}")

        response = self.client.chat.completions.create(
            model="gpt-3.5-turbo",
            messages=[
                {"role": "user", "content": prompt}
            ]
        )
        return response.choices[0].message.content