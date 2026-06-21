package com.kafka.Project.controller;

import com.kafka.Project.config.KafkaProducerConfig;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    private final KafkaProducerConfig producer;

    public KafkaController(KafkaProducerConfig producer){
        this.producer = producer;
    }

    @PostMapping("/send")
    public String send (@RequestParam String message){
        producer.sendMessage(message);
        return "Message sent: "+ message;
    }
}
