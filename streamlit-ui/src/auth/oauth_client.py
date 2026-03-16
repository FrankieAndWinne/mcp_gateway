from src.model.user_session import UserSession

class OAuthClient:
    """
    Replace this placeholder with the real company OAuth implementation.
    Expected flow:
    1. Redirect to corporate auth URL
    2. Exchange code for token
    3. Call userinfo endpoint
    4. Map AD groups into UserSession
    """

    def build_login_url(self) -> str:
        return "#replace-with-corporate-oauth-url"

    def exchange_code(self, code: str) -> UserSession:
        raise NotImplementedError("Implement corporate OAuth code exchange here")
