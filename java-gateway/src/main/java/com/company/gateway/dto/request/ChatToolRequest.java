package com.company.gateway.dto.request;

import com.company.gateway.model.UserContext;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ChatToolRequest {
    @NotBlank
    private String sessionId;
    @NotNull
    @Valid
    private UserContext user;
    @NotBlank
    private String message;
    private String selectedTool;

    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }
    public UserContext getUser() { return user; }
    public void setUser(UserContext user) { this.user = user; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getSelectedTool() { return selectedTool; }
    public void setSelectedTool(String selectedTool) { this.selectedTool = selectedTool; }
}
