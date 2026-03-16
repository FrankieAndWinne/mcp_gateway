from dataclasses import dataclass, asdict
from typing import List

@dataclass
class UserSession:
    user_id: str
    display_name: str
    email: str
    groups: List[str]
    authenticated: bool = False

    def to_gateway_dict(self) -> dict:
        return {
            "userId": self.user_id,
            "displayName": self.display_name,
            "email": self.email,
            "groups": self.groups,
        }

    def to_dict(self) -> dict:
        return asdict(self)
