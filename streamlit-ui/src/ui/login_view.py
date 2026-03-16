import streamlit as st
from src.auth.session_manager import SessionManager
from src.model.user_session import UserSession
from src.service.login_service import LoginService


def render_login() -> None:
    st.title("Department Jira Chat")
    st.caption("Phase 1 internal read-only Jira productivity portal")
    st.write("Use your corporate account to enter the application.")

    mode = st.radio("Login mode", ["Mock login", "Corporate OAuth placeholder"], horizontal=True)

    if mode == "Mock login":
        if st.button("Login as allowed test user"):
            user = UserSession(
                user_id="u12345",
                display_name="Frankie Fan",
                email="frankie@example.com",
                groups=["jira-chat-users", "dept-engineering"],
                authenticated=True,
            )
            if not LoginService().authorize(user):
                st.error("You are not authorized to access this application.")
                return
            SessionManager.set_user(user)
            st.rerun()
    else:
        st.info("Replace the placeholder flow with your company OAuth integration.")
        st.button("Login with Corporate OAuth", disabled=True)
