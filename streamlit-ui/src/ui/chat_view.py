import streamlit as st
from src.auth.session_manager import SessionManager
from src.service.chat_service import ChatService
from src.ui.components import render_json_block

TOOLS = ["AUTO", "SEARCH_PROJECTS", "GET_ISSUE_DATA", "GET_ISSUE_COMMENTS"]


def render_chat() -> None:
    user = SessionManager.get_user()
    if not user:
        st.warning("Please login first.")
        return

    st.title("Department Jira Chatbot")

    with st.sidebar:
        st.subheader("Session")
        st.write(f"**User**: {user.display_name}")
        st.write(f"**Email**: {user.email}")
        st.write("**Groups**:")
        for group in user.groups:
            st.write(f"- {group}")
        selected_tool = st.selectbox("Tool mode", TOOLS)
        if st.button("Logout"):
            SessionManager.logout()
            st.rerun()

    if "messages" not in st.session_state:
        st.session_state["messages"] = []

    for msg in st.session_state["messages"]:
        with st.chat_message(msg["role"]):
            st.write(msg["content"])
            if msg.get("data") is not None:
                render_json_block(msg["data"])

    prompt = st.chat_input("Ask Jira something...")
    if prompt:
        st.session_state["messages"].append({"role": "user", "content": prompt})
        service = ChatService()
        try:
            result = service.send_message(user, prompt, None if selected_tool == "AUTO" else selected_tool)
            st.session_state["messages"].append({
                "role": "assistant",
                "content": result.get("message", "No response"),
                "data": result.get("data"),
            })
        except Exception as ex:
            st.session_state["messages"].append({"role": "assistant", "content": f"Error: {str(ex)}"})
        st.rerun()
