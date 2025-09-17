package com.myproject.logs.metrics_service.services;

import com.myproject.logs.metrics_service.models.LogEvent;
import com.myproject.logs.metrics_service.models.MetricsEvent;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class MetricsAggregator {
    private final Map<String, ServiceMetrics> metricsByService = new ConcurrentHashMap<>();

    public void updateMetrics(LogEvent log) {
        metricsByService
                .computeIfAbsent(log.service(), k -> new ServiceMetrics())
                .update(log);
    }

    public MetricsEvent getMetricsForService(String service) {
        ServiceMetrics serviceMetrics = metricsByService.get(service);
        if (serviceMetrics != null) return serviceMetrics.toMetricsEvent(service);
        return null;
    }

    public Map<String, MetricsEvent> getAllMetrics() {
        return metricsByService.entrySet().stream().
                collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> e.getValue().toMetricsEvent(e.getKey())
                ));
    }
}
