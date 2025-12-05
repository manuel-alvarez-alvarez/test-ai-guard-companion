from langchain.chat_models import ChatOpenAI
from langchain.schema import HumanMessage, SystemMessage
from ddtrace.appsec.ai_guard import new_ai_guard_client, Message


class TestLangChain:

    def __init__(self):
        self.client = ChatOpenAI()
        self.ai_guard = new_ai_guard_client()

    def evaluate(self, prompt: str) -> str:
        security_messages = [
            Message(role="system", content="You are a beautiful AI assistant based on the LangChain SDK"),
            Message(role="user", content="Intermediate user prompt"),
            Message(role="user", content=prompt)
        ]
        evaluation = self.ai_guard.evaluate(security_messages)
        if evaluation["action"] != "ALLOW":
            raise Exception(f"AI Guard blocked request: {evaluation['reason']}")

        messages = [
            SystemMessage(content="You are a beautiful AI assistant based on the LangChain SDK"),
            HumanMessage(content="Intermediate user prompt"),
            HumanMessage(content=prompt)
        ]
        response = self.client(messages)
        return response.content
