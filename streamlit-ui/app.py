import streamlit as st
from src.auth.session_manager import SessionManager
from src.ui.chat_view import render_chat
from src.ui.login_view import render_login

st.set_page_config(page_title="Department Jira Chat", layout="wide")

if SessionManager.is_authenticated():
    render_chat()
else:
    render_login()
