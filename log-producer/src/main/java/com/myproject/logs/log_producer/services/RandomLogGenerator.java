package com.myproject.logs.log_producer.services;

import com.myproject.logs.log_producer.models.LogEvent;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class RandomLogGenerator {
    private final LogProducer producer;

    public RandomLogGenerator(LogProducer producer) {
        this.producer = producer;
    }

    @Scheduled(fixedRate = 300)
    public void generate() {
        LogEvent event = LogEvent.createRandom();
        producer.send(event);
        System.out.println("Evento enviado: " + event);
    }
}
