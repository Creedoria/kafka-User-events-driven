package com.kafka.Project.controller;

import com.kafka.Project.UserEventConfig.UserEventProducer;
import com.kafka.Project.model.UserEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user-events")
public class UserEventController {

    @Autowired
    private UserEventProducer userEventProducer;

    @PostMapping("/send")
    public String sendUserEvent(@RequestBody UserEvent userEvent) {
        userEventProducer.publish(userEvent);
        return "User event sent: " + userEvent;
    }
}
