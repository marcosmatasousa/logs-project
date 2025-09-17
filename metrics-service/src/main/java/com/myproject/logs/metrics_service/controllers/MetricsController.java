package com.myproject.logs.metrics_service.controllers;

import com.myproject.logs.metrics_service.models.MetricsEvent;
import com.myproject.logs.metrics_service.services.MetricsAggregator;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/metrics")
public class MetricsController {
    private final MetricsAggregator metricsAggregator;

    public MetricsController(MetricsAggregator metricsAggregator) {
        this.metricsAggregator = metricsAggregator;
    }

    @GetMapping("/{service}")
    public ResponseEntity<MetricsEvent> getMetricsForService(@PathVariable String service) {
        MetricsEvent metrics = metricsAggregator.getMetricsForService(service);
        if (metrics == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(metrics);
    }

    @GetMapping
    public Map<String, MetricsEvent> getMetricsForAllServices() {
        return metricsAggregator.getAllMetrics();
    }
}
