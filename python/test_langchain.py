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
            model=getattr(self.client, "model_name", None),
            messages=[
                {"role": "system", "content": messages[0].content},
                {"role": "user", "content": messages[1].content},
                {"role": "user", "content": messages[2].content}
            ]
        )
        return response.content