package com.company.gateway.service.jira;

import com.company.gateway.client.jira.JiraApiClient;
import com.company.gateway.config.JiraProperties;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class JiraSearchService {
    private final JiraApiClient jiraApiClient;
    private final JiraProjectRestrictionService restrictionService;
    private final JiraProperties jiraProperties;

    public JiraSearchService(JiraApiClient jiraApiClient,
                             JiraProjectRestrictionService restrictionService,
                             JiraProperties jiraProperties) {
        this.jiraApiClient = jiraApiClient;
        this.restrictionService = restrictionService;
        this.jiraProperties = jiraProperties;
    }

    public Map<String, Object> searchProjects(String keyword) {
        return jiraApiClient.getWithQuery("/project/search", Map.of("query", keyword));
    }

    public Map<String, Object> searchByJql(String rawJql) {
        Map<String, Object> body = new HashMap<>();
        String restrictedJql = restrictionService.buildRestrictedProjectJqlClause() + " AND (" + rawJql + ")";
        body.put("jql", restrictedJql);
        body.put("maxResults", jiraProperties.getDefaultMaxResults());
        body.put("fields", new String[] {"summary", "description", "status", "priority", "assignee", "reporter", "created", "updated", "labels", "components", "fixVersions", "issuelinks"});
        return jiraApiClient.post("/search", body);
    }
}
