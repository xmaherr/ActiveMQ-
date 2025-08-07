package com.example.publisher_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
public class MessageSender {

    @Autowired
    private JmsTemplate jmsTemplate;

    public void sendToTopic(String message) {
        jmsTemplate.convertAndSend("my-queue", message);
        System.out.println("Message sent :" + message);
    }
}
