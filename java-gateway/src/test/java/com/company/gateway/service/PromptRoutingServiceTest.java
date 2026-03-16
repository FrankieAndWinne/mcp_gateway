package com.company.gateway.service;

import com.company.gateway.model.ToolType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PromptRoutingServiceTest {
    private final PromptRoutingService service = new PromptRoutingService();

    @Test
    void shouldResolveCommentsTool() {
        Assertions.assertEquals(ToolType.GET_ISSUE_COMMENTS, service.resolveTool(null, "show comments for HKMA-123"));
    }

    @Test
    void shouldExtractIssueKey() {
        Assertions.assertEquals("HKMA-123", service.extractIssueKey("get issue HKMA-123"));
    }
}
