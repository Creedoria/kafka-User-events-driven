package com.kafka.Project.model;

public record UserEvent(
        String userId,
        String eventType,
        String email
) {}