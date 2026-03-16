package com.company.gateway.service;

import com.company.gateway.model.ToolType;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

@Service
public class PromptRoutingService {
    private static final Pattern ISSUE_KEY_PATTERN = Pattern.compile("[A-Z][A-Z0-9_]+-\\d+");

    public ToolType resolveTool(String selectedTool, String message) {
        if (selectedTool != null && !selectedTool.isBlank()) {
            return ToolType.valueOf(selectedTool.trim().toUpperCase());
        }
        String normalized = message.toLowerCase();
        if (normalized.contains("comment")) {
            return ToolType.GET_ISSUE_COMMENTS;
        }
        if (normalized.contains("project")) {
            return ToolType.SEARCH_PROJECTS;
        }
        if (normalized.contains("issue") || ISSUE_KEY_PATTERN.matcher(message).find()) {
            return ToolType.GET_ISSUE_DATA;
        }
        throw new IllegalArgumentException("Unable to determine tool from prompt");
    }

    public String extractIssueKey(String message) {
        return ISSUE_KEY_PATTERN.matcher(message)
                .results()
                .map(result -> result.group())
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Issue key not found in prompt"));
    }

    public String extractSearchKeyword(String message) {
        String normalized = message.replace("search projects", "")
                .replace("search project", "")
                .replace("projects", "")
                .trim();
        return normalized.isBlank() ? message : normalized;
    }
}
