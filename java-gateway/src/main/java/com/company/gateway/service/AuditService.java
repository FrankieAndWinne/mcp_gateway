package com.company.gateway.service;

import com.company.gateway.model.AuditEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AuditService {
    private static final Logger LOGGER = LoggerFactory.getLogger(AuditService.class);

    public void log(AuditEvent event) {
        LOGGER.info("AUDIT sessionId={} userId={} email={} tool={} target={} success={} latencyMs={} error={}",
                event.sessionId(),
                event.userId(),
                event.email(),
                event.tool(),
                event.target(),
                event.success(),
                event.latencyMs(),
                event.errorMessage());
    }
}
