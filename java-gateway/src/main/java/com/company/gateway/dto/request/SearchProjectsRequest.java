package com.company.gateway.dto.request;

import com.company.gateway.model.UserContext;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class SearchProjectsRequest {
    @NotNull @Valid
    private UserContext user;
    @NotBlank
    private String query;

    public UserContext getUser() { return user; }
    public void setUser(UserContext user) { this.user = user; }
    public String getQuery() { return query; }
    public void setQuery(String query) { this.query = query; }
}
