import requests
from src.config.settings import Settings

class GatewayClient:
    def __init__(self) -> None:
        self.base_url = Settings.GATEWAY_BASE_URL.rstrip("/")

    def execute_chat(self, session_id: str, user: dict, message: str, selected_tool: str | None = None) -> dict:
        payload = {
            "sessionId": session_id,
            "user": user,
            "message": message,
            "selectedTool": selected_tool,
        }
        response = requests.post(f"{self.base_url}/api/chat/execute", json=payload, timeout=30)
        response.raise_for_status()
        return response.json()
