package com.company.gateway.controller;

import com.company.gateway.dto.response.ToolResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ErrorHandler {
    @ExceptionHandler(SecurityException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ToolResponse handleForbidden(SecurityException ex) {
        return ToolResponse.failure("UNKNOWN", ex.getMessage());
    }

    @ExceptionHandler({IllegalArgumentException.class, MethodArgumentNotValidException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ToolResponse handleBadRequest(Exception ex) {
        return ToolResponse.failure("UNKNOWN", ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ToolResponse handleGeneric(Exception ex) {
        return ToolResponse.failure("UNKNOWN", "Internal server error: " + ex.getMessage());
    }
}
