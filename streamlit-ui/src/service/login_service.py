from src.auth.group_authorizer import has_allowed_group
from src.model.user_session import UserSession

class LoginService:
    def authorize(self, user: UserSession) -> bool:
        return user.authenticated and has_allowed_group(user.groups)
