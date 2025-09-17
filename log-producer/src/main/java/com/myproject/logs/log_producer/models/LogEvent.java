package com.myproject.logs.log_producer.models;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

public record LogEvent(
        String id,
        String service,
        long timestamp,
        String message,
        String type,
        long latencyMs
) {
    public static LogEvent createRandom() {
        String[] services = { "login", "payment", "comments", "support" };
        String[] types = { "SUCCESS", "WARNING", "ERROR" };
        Random random = new java.util.Random();
        int randomIndexServices = random.nextInt(services.length);
        int randomIndexTypes = random.nextInt(types.length);
        String type = types[randomIndexTypes];
        String service = services[randomIndexServices];

        String message = type.equalsIgnoreCase("SUCCESS") ? "Request processed successfully" :
                type.equalsIgnoreCase("WARNING") ? "Request processed successfully, but latency was too high" :
                        "Request failed";

        long latencyMs = type.equalsIgnoreCase("SUCCESS") ? 1 + random.nextInt(5000) :
                type.equalsIgnoreCase("WARNING") ? 5000 + random.nextInt(10000) :
                        1 + random.nextInt(15000);

        return new LogEvent(
                UUID.randomUUID().toString(),
                service,
                System.currentTimeMillis(),
                message,
                type,
                latencyMs
        );
    }
}
