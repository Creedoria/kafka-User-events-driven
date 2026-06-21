package com.kafka.Project.UserEventConfig;

import com.kafka.Project.model.UserEvent;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class UserEventConsumer {

    @KafkaListener(topics = "user-events", groupId = "user-event-group")
    public void consume(ConsumerRecord<String, UserEvent> record) {

        System.out.println(
                "Key=" + record.key()
                        + ", Partition=" + record.partition()
                        + ", Offset=" + record.offset()
                        + ", Value=" + record.value()
                        + " Timestamp=" + record.timestamp()
        );
    }
}