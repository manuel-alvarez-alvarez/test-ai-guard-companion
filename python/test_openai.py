from ddtrace.appsec.ai_guard import new_ai_guard_client, Message
from openai import OpenAI


class SecurityError(Exception):
    pass


class TestOpenAI:
    def __init__(self):
        self.ai_guard = new_ai_guard_client()
        self.client = OpenAI()

    def evaluate(self, prompt: str) -> str:
        messages = [
            Message(role="user", content=prompt)
        ]
        evaluation = self.ai_guard.evaluate(messages)
        if evaluation["action"] != "ALLOW":
            raise SecurityError(f"AI Guard blocked request: {evaluation['reason']}")

        response = self.client.chat.completions.create(
            model="gpt-3.5-turbo",
            messages=[
                {"role": "user", "content": prompt}
            ]
        )
        return response.choices[0].message.content
