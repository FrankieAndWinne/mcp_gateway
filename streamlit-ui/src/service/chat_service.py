import uuid
from src.client.gateway_client import GatewayClient
from src.model.user_session import UserSession

class ChatService:
    def __init__(self) -> None:
        self.gateway_client = GatewayClient()

    def send_message(self, user_session: UserSession, message: str, selected_tool: str | None = None) -> dict:
        return self.gateway_client.execute_chat(
            session_id=str(uuid.uuid4()),
            user=user_session.to_gateway_dict(),
            message=message,
            selected_tool=selected_tool,
        )
