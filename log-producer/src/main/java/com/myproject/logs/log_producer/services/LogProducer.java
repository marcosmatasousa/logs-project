package com.myproject.logs.log_producer.services;

import com.myproject.logs.log_producer.models.LogEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class LogProducer {
    private final static String TOPIC = "logs.raw";
    private final KafkaTemplate<String, LogEvent> kafkaTemplate;

    public LogProducer(KafkaTemplate<String, LogEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(LogEvent event) {
        kafkaTemplate.send(TOPIC, event);
    }
}
