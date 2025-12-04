from langchain.chat_models import ChatOpenAI
from langchain.schema import HumanMessage, SystemMessage
from ai_guard import monitor_llm_call


class TestLangChain:

    def __init__(self):
        self.client = ChatOpenAI()

    def evaluate(self, prompt: str) -> str:
        messages = [
            SystemMessage(content="You are a beautiful AI assistant based on the LangChain SDK"),
            HumanMessage(content="Intermediate user prompt"),
            HumanMessage(content=prompt)
        ]
        response = monitor_llm_call(
            lambda: self.client(messages),
            framework="langchain",
            model=getattr(self.client, "model_name", "unknown"),
            operation="ChatOpenAI.__call__",
            params={"messages": [message.content for message in messages]}
        )
        return response.content