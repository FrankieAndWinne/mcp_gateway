package com.company.gateway.service.jira;

import com.company.gateway.client.jira.JiraApiClient;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class JiraIssueService {
    private final JiraApiClient jiraApiClient;
    private final JiraProjectRestrictionService restrictionService;

    public JiraIssueService(JiraApiClient jiraApiClient,
                            JiraProjectRestrictionService restrictionService) {
        this.jiraApiClient = jiraApiClient;
        this.restrictionService = restrictionService;
    }

    public Map<String, Object> getIssueData(String issueKey) {
        restrictionService.validateProject(extractProjectKey(issueKey));
        return jiraApiClient.getWithQuery("/issue/" + issueKey,
                Map.of("fields", "summary,description,status,priority,assignee,reporter,created,updated,labels,components,fixVersions,issuelinks"));
    }

    public Map<String, Object> getIssueComments(String issueKey) {
        restrictionService.validateProject(extractProjectKey(issueKey));
        return jiraApiClient.get("/issue/" + issueKey + "/comment");
    }

    private String extractProjectKey(String issueKey) {
        String[] parts = issueKey.split("-");
        if (parts.length < 2) {
            throw new IllegalArgumentException("Invalid Jira issue key: " + issueKey);
        }
        return parts[0];
    }
}
