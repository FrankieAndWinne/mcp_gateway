package com.company.gateway.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Arrays;
import java.util.List;

@ConfigurationProperties(prefix = "jira")
public class JiraProperties {
    private String baseUrl;
    private String username;
    private String password;
    private String allowedProjects;
    private int defaultMaxResults = 20;

    public String getBaseUrl() { return baseUrl; }
    public void setBaseUrl(String baseUrl) { this.baseUrl = baseUrl; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getAllowedProjects() { return allowedProjects; }
    public void setAllowedProjects(String allowedProjects) { this.allowedProjects = allowedProjects; }
    public int getDefaultMaxResults() { return defaultMaxResults; }
    public void setDefaultMaxResults(int defaultMaxResults) { this.defaultMaxResults = defaultMaxResults; }

    public List<String> getAllowedProjectList() {
        return Arrays.stream((allowedProjects == null ? "" : allowedProjects).split(","))
                .map(String::trim)
                .filter(value -> !value.isBlank())
                .toList();
    }
}
