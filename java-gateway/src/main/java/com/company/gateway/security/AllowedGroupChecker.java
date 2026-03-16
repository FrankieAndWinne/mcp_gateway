package com.company.gateway.security;

import com.company.gateway.config.SecurityProperties;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AllowedGroupChecker {
    private final SecurityProperties securityProperties;

    public AllowedGroupChecker(SecurityProperties securityProperties) {
        this.securityProperties = securityProperties;
    }

    public boolean hasAllowedGroup(List<String> groups) {
        if (groups == null || groups.isEmpty()) {
            return false;
        }
        return groups.stream().anyMatch(group -> securityProperties.getAllowedGroupsList().contains(group));
    }
}
