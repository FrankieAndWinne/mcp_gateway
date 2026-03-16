import streamlit as st
from src.model.user_session import UserSession

class SessionManager:
    USER_KEY = "user"
    AUTH_KEY = "authenticated"
    MSG_KEY = "messages"

    @staticmethod
    def set_user(user: UserSession) -> None:
        st.session_state[SessionManager.USER_KEY] = user
        st.session_state[SessionManager.AUTH_KEY] = True

    @staticmethod
    def get_user() -> UserSession | None:
        return st.session_state.get(SessionManager.USER_KEY)

    @staticmethod
    def is_authenticated() -> bool:
        return bool(st.session_state.get(SessionManager.AUTH_KEY, False))

    @staticmethod
    def logout() -> None:
        for key in [SessionManager.USER_KEY, SessionManager.AUTH_KEY, SessionManager.MSG_KEY]:
            if key in st.session_state:
                del st.session_state[key]
