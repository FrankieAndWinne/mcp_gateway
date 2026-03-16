# Enterprise MCP Phase 1 Starter

This bundle contains a Phase 1 internal enterprise tool gateway implementation for:
- Streamlit-based department chat UI
- Java 21 Spring Boot gateway
- Jira read-only tools via service account
- Kubernetes manifests for IKP-style deployment

## Modules
- `java-gateway/` — Java 21 gateway with tool routing, authorization, audit logging, and Jira integration
- `streamlit-ui/` — Streamlit chat portal with login placeholder, group checks, and gateway integration
- `k8s/` — sample manifests for deployment

## Phase 1 tools
- `search_projects`
- `get_issue_data`
- `get_issue_comments`

## Security model
- User authenticates in Streamlit
- Streamlit passes user context to Java gateway
- Java gateway re-validates allowed groups
- Java gateway uses Jira service account from environment variables
- Jira results are restricted to configured project allowlist

## Notes
- OAuth in Streamlit is scaffolded behind an abstraction. Replace the placeholder implementation with your company OAuth endpoints.
- The Java gateway is REST-first but structured so you can add an MCP adapter later.
