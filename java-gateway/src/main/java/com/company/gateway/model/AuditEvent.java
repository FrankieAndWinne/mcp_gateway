package com.company.gateway.model;

public record AuditEvent(
        String sessionId,
        String userId,
        String email,
        String tool,
        String target,
        boolean success,
        long latencyMs,
        String errorMessage
) {}
