package com.myproject.logs.metrics_service.consumers;

import com.myproject.logs.metrics_service.models.LogEvent;
import com.myproject.logs.metrics_service.services.MetricsAggregator;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class LogEventConsumer {
    public final MetricsAggregator metricsAggregator;

    public LogEventConsumer(MetricsAggregator metricsAggregator) {
        this.metricsAggregator = metricsAggregator;
    }

    @KafkaListener(topics = "logs.raw", groupId = "metrics-group")
    public void consume(LogEvent log) {
        System.out.println(log);
        metricsAggregator.updateMetrics(log);
    }
}
