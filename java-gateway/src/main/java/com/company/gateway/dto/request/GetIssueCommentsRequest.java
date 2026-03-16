package com.company.gateway.dto.request;

import com.company.gateway.model.UserContext;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class GetIssueCommentsRequest {
    @NotNull @Valid
    private UserContext user;
    @NotBlank
    private String issueKey;

    public UserContext getUser() { return user; }
    public void setUser(UserContext user) { this.user = user; }
    public String getIssueKey() { return issueKey; }
    public void setIssueKey(String issueKey) { this.issueKey = issueKey; }
}
