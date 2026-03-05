package com.order_service.interfaces.rest.dto;

import java.time.Instant;

public class ApiResponse<T> {

    private String service;
    private String path;
    private String traceId;
    private Instant timestamp;
    private T data;

    public ApiResponse() {
    }

    public ApiResponse(String service, String path, String traceId, Instant timestamp, T data) {
        this.service = service;
        this.path = path;
        this.traceId = traceId;
        this.timestamp = timestamp;
        this.data = data;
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

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}

