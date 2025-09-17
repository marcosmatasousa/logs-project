package com.myproject.logs.metrics_service.services;

import com.myproject.logs.metrics_service.models.LogEvent;
import com.myproject.logs.metrics_service.models.MetricsEvent;
import org.springframework.stereotype.Service;

@Service
public class ServiceMetrics {
    private long totalLogs = 0;
    private long successCount = 0;
    private long warningCount;
    private long errorCount = 0;
    private long totalLatency = 0;
    private long minLatency = Long.MAX_VALUE;
    private long maxLatency = Long.MIN_VALUE;
    private long lastUpdate = 0;

    public synchronized void update(LogEvent log) {
        totalLogs++;
        if (log.type().equalsIgnoreCase("SUCCESS")) {
            successCount++;
        } else if (log.type().equalsIgnoreCase("WARNING")) {
            warningCount++;
        } else {
            errorCount++;
        }

        this.totalLatency += log.latencyMs();
        long latency = log.latencyMs();
        this.lastUpdate = System.currentTimeMillis();

        this.minLatency = Math.min(minLatency, latency);
        this.maxLatency = Math.max(maxLatency, latency);
    }

    public MetricsEvent toMetricsEvent(String service) {
        double successRate = totalLogs > 0 ? (successCount * 100.0 / totalLogs) : 0.0;
        double errorRate = totalLogs > 0 ? (errorCount * 100.0 / totalLogs) : 0.0;
        double warningRate = totalLogs > 0 ? (warningCount * 100.0 / totalLogs) : 0.0;
        double avgLatency = totalLogs > 0 ? (totalLatency * 1.0 / totalLogs ) : 0.0;

        return new MetricsEvent(
                service,
                totalLogs,
                successCount,
                errorCount,
                successRate,
                errorRate,
                warningRate,
                avgLatency,
                minLatency,
                maxLatency,
                lastUpdate
        );
    }
}
