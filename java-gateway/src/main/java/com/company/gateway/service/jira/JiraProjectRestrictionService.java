package com.company.gateway.service.jira;

import com.company.gateway.config.JiraProperties;
import org.springframework.stereotype.Service;

@Service
public class JiraProjectRestrictionService {
    private final JiraProperties jiraProperties;

    public JiraProjectRestrictionService(JiraProperties jiraProperties) {
        this.jiraProperties = jiraProperties;
    }

    public void validateProject(String projectKey) {
        if (!jiraProperties.getAllowedProjectList().contains(projectKey)) {
            throw new IllegalArgumentException("Project is not in allowed Jira scope: " + projectKey);
        }
    }

    public String buildRestrictedProjectJqlClause() {
        return "project in (" + String.join(",", jiraProperties.getAllowedProjectList()) + ")";
    }
}
