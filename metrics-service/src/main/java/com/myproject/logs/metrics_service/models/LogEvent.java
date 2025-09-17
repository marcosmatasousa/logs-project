package com.myproject.logs.metrics_service.models;

public record LogEvent(
        String id,
        String service,
        long timestamp,
        String message,
        String type,
        long latencyMs
) {}
