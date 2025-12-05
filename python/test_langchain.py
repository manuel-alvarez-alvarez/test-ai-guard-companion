from ddtrace.appsec.ai_guard import Message, new_ai_guard_client
from langchain.chat_models import ChatOpenAI
from langchain.schema import HumanMessage, SystemMessage


class TestLangChain:

    def __init__(self):
        self.ai_guard = new_ai_guard_client()
        self.client = ChatOpenAI()

    def evaluate(self, prompt: str) -> str:
        messages = [
            SystemMessage(content="You are a beautiful AI assistant based on the LangChain SDK"),
            HumanMessage(content="Intermediate user prompt"),
            HumanMessage(content=prompt)
        ]
        ai_guard_messages = [
            Message(role="system", content="You are a beautiful AI assistant based on the LangChain SDK"),
            Message(role="user", content="Intermediate user prompt"),
            Message(role="user", content=prompt)
        ]
        evaluation = self.ai_guard.evaluate(ai_guard_messages)
        if evaluation["action"] != "ALLOW":
            raise Exception(f"AI Guard blocked request: {evaluation['reason']}")

        response = self.client(messages)
        return response.content