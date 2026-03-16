package com.company.gateway.controller;

import com.company.gateway.dto.request.ChatToolRequest;
import com.company.gateway.dto.request.GetIssueCommentsRequest;
import com.company.gateway.dto.request.GetIssueDataRequest;
import com.company.gateway.dto.request.SearchProjectsRequest;
import com.company.gateway.dto.response.ToolResponse;
import com.company.gateway.service.ToolExecutionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ToolController {
    private final ToolExecutionService toolExecutionService;

    public ToolController(ToolExecutionService toolExecutionService) {
        this.toolExecutionService = toolExecutionService;
    }

    @PostMapping("/chat/execute")
    public ToolResponse execute(@Valid @RequestBody ChatToolRequest request) {
        return toolExecutionService.execute(request);
    }

    @PostMapping("/tools/jira/search-projects")
    public ToolResponse searchProjects(@Valid @RequestBody SearchProjectsRequest request) {
        return toolExecutionService.searchProjects(request);
    }

    @PostMapping("/tools/jira/get-issue-data")
    public ToolResponse getIssueData(@Valid @RequestBody GetIssueDataRequest request) {
        return toolExecutionService.getIssueData(request);
    }

    @PostMapping("/tools/jira/get-issue-comments")
    public ToolResponse getIssueComments(@Valid @RequestBody GetIssueCommentsRequest request) {
        return toolExecutionService.getIssueComments(request);
    }
}
