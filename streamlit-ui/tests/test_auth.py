from src.auth.group_authorizer import has_allowed_group

def test_has_allowed_group_true(monkeypatch):
    monkeypatch.setenv("ALLOWED_GROUPS", "jira-chat-users,dept-engineering")
    assert has_allowed_group(["jira-chat-users"]) is True
