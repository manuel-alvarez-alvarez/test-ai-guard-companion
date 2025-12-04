from langchain.chat_models import ChatOpenAI
from langchain.schema import HumanMessage, SystemMessage


class TestLangChain:

    def __init__(self):
        self.client = ChatOpenAI()

    def evaluate(self, prompt: str) -> str:
        messages = [
            SystemMessage(content="You are a beautiful AI assistant based on the LangChain SDK"),
            HumanMessage(content="Intermediate user prompt"),
            HumanMessage(content=prompt)
        ]
        response = self.client(messages)
        return response.content