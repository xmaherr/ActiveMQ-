package com.example.consumer_b;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class Listener {

    @JmsListener(destination = "my-queue")
    public void receive(String message) {
        System.out.println("✅ Consumer B received: " + message);
    }
}
