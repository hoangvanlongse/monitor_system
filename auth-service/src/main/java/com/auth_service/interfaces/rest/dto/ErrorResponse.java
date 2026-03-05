package com.auth_service.interfaces.rest.dto;

import java.time.Instant;

public class ErrorResponse {

    private String service;
    private String path;
    private String traceId;
    private Instant timestamp;
    private String message;

    public ErrorResponse() {
    }

    public ErrorResponse(String service, String path, String traceId, Instant timestamp, String message) {
        this.service = service;
        this.path = path;
        this.traceId = traceId;
        this.timestamp = timestamp;
        this.message = message;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getTraceId() {
        return traceId;
    }

    public void setTraceId(String traceId) {
        this.traceId = traceId;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

