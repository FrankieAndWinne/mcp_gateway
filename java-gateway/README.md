# Java Gateway

## Run locally
```bash
export $(cat .env.example | xargs)
./mvnw spring-boot:run
```

## Endpoints
- `GET /actuator/health`
- `POST /api/chat/execute`
- `POST /api/tools/jira/search-projects`
- `POST /api/tools/jira/get-issue-data`
- `POST /api/tools/jira/get-issue-comments`

## Design
- REST-first gateway
- MCP-ready service abstractions
- Read-only Jira access via service account
- AD-group-based authorization using forwarded user context
- Audit logging for all tool calls
