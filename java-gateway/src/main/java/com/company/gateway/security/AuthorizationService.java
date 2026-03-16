package com.company.gateway.security;

import com.company.gateway.model.UserContext;
import org.springframework.stereotype.Service;

@Service
public class AuthorizationService {
    private final AllowedGroupChecker allowedGroupChecker;

    public AuthorizationService(AllowedGroupChecker allowedGroupChecker) {
        this.allowedGroupChecker = allowedGroupChecker;
    }

    public void validateAccess(UserContext userContext) {
        if (userContext == null) {
            throw new IllegalArgumentException("User context is required");
        }
        if (!allowedGroupChecker.hasAllowedGroup(userContext.getGroups())) {
            throw new SecurityException("User is not authorized to access this application");
        }
    }
}
