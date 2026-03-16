import json
import streamlit as st

def render_json_block(data: dict | list | str) -> None:
    if isinstance(data, (dict, list)):
        st.code(json.dumps(data, indent=2), language="json")
    else:
        st.write(data)
