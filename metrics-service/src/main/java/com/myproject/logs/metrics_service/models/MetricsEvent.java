package com.myproject.logs.metrics_service.models;

public record MetricsEvent(
        String service,
        long totalLogs,
        long successCount,
        long errorCount,
        double successRate,
        double errorRate,
        double warningRate,
        double avgLatency,
        long minLatency,
        long maxLatency,
        long lastUpdate
) {}
