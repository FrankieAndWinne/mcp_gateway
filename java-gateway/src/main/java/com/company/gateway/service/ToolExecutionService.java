package com.company.gateway.service;

import com.company.gateway.dto.request.ChatToolRequest;
import com.company.gateway.dto.request.GetIssueCommentsRequest;
import com.company.gateway.dto.request.GetIssueDataRequest;
import com.company.gateway.dto.request.SearchProjectsRequest;
import com.company.gateway.dto.response.ToolResponse;
import com.company.gateway.model.AuditEvent;
import com.company.gateway.model.ToolType;
import com.company.gateway.security.AuthorizationService;
import com.company.gateway.service.jira.JiraIssueService;
import com.company.gateway.service.jira.JiraSearchService;
import org.springframework.stereotype.Service;

@Service
public class ToolExecutionService {
    private final AuthorizationService authorizationService;
    private final PromptRoutingService promptRoutingService;
    private final JiraSearchService jiraSearchService;
    private final JiraIssueService jiraIssueService;
    private final AuditService auditService;

    public ToolExecutionService(AuthorizationService authorizationService,
                                PromptRoutingService promptRoutingService,
                                JiraSearchService jiraSearchService,
                                JiraIssueService jiraIssueService,
                                AuditService auditService) {
        this.authorizationService = authorizationService;
        this.promptRoutingService = promptRoutingService;
        this.jiraSearchService = jiraSearchService;
        this.jiraIssueService = jiraIssueService;
        this.auditService = auditService;
    }

    public ToolResponse execute(ChatToolRequest request) {
        long start = System.currentTimeMillis();
        ToolType toolType = null;
        String target = null;
        try {
            authorizationService.validateAccess(request.getUser());
            toolType = promptRoutingService.resolveTool(request.getSelectedTool(), request.getMessage());
            ToolResponse response;
            switch (toolType) {
                case SEARCH_PROJECTS -> {
                    String message = request.getMessage().trim();
                    if (message.toLowerCase().contains("jql:")) {
                        target = message.substring(message.toLowerCase().indexOf("jql:") + 4).trim();
                        response = ToolResponse.success(toolType.name(), jiraSearchService.searchByJql(target), "JQL search executed successfully");
                    } else {
                        target = promptRoutingService.extractSearchKeyword(message);
                        response = ToolResponse.success(toolType.name(), jiraSearchService.searchProjects(target), "Projects retrieved successfully");
                    }
                }
                case GET_ISSUE_DATA -> {
                    target = promptRoutingService.extractIssueKey(request.getMessage());
                    response = ToolResponse.success(toolType.name(), jiraIssueService.getIssueData(target), "Issue data retrieved successfully");
                }
                case GET_ISSUE_COMMENTS -> {
                    target = promptRoutingService.extractIssueKey(request.getMessage());
                    response = ToolResponse.success(toolType.name(), jiraIssueService.getIssueComments(target), "Issue comments retrieved successfully");
                }
                default -> throw new IllegalArgumentException("Unsupported tool type");
            }
            auditService.log(new AuditEvent(request.getSessionId(), request.getUser().getUserId(), request.getUser().getEmail(), toolType.name(), target, true, System.currentTimeMillis() - start, null));
            return response;
        } catch (RuntimeException ex) {
            auditService.log(new AuditEvent(request.getSessionId(), request.getUser() != null ? request.getUser().getUserId() : "UNKNOWN", request.getUser() != null ? request.getUser().getEmail() : "UNKNOWN", toolType != null ? toolType.name() : "UNKNOWN", target, false, System.currentTimeMillis() - start, ex.getMessage()));
            throw ex;
        }
    }

    public ToolResponse searchProjects(SearchProjectsRequest request) {
        authorizationService.validateAccess(request.getUser());
        return ToolResponse.success("SEARCH_PROJECTS", jiraSearchService.searchProjects(request.getQuery()), "Projects retrieved successfully");
    }

    public ToolResponse getIssueData(GetIssueDataRequest request) {
        authorizationService.validateAccess(request.getUser());
        return ToolResponse.success("GET_ISSUE_DATA", jiraIssueService.getIssueData(request.getIssueKey()), "Issue data retrieved successfully");
    }

    public ToolResponse getIssueComments(GetIssueCommentsRequest request) {
        authorizationService.validateAccess(request.getUser());
        return ToolResponse.success("GET_ISSUE_COMMENTS", jiraIssueService.getIssueComments(request.getIssueKey()), "Issue comments retrieved successfully");
    }
}
