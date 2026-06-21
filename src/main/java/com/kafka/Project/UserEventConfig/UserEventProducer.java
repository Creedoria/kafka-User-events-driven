package com.kafka.Project.UserEventConfig;

import com.kafka.Project.model.UserEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class UserEventProducer {

    @Autowired
    private KafkaTemplate<String, UserEvent> kafkaTemplate;

    public void publish(UserEvent event) {

        kafkaTemplate.send(
                "user-events",
                event
        );
    }
}