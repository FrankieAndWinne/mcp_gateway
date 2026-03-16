package com.company.gateway.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Arrays;
import java.util.List;

@ConfigurationProperties(prefix = "security")
public class SecurityProperties {
    private String allowedGroups;

    public String getAllowedGroups() { return allowedGroups; }
    public void setAllowedGroups(String allowedGroups) { this.allowedGroups = allowedGroups; }

    public List<String> getAllowedGroupsList() {
        return Arrays.stream((allowedGroups == null ? "" : allowedGroups).split(","))
                .map(String::trim)
                .filter(value -> !value.isBlank())
                .toList();
    }
}
