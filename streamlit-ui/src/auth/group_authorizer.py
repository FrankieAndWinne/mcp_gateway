from src.config.settings import Settings

def has_allowed_group(user_groups: list[str]) -> bool:
    return any(group in Settings.ALLOWED_GROUPS for group in user_groups)
