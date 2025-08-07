package com.example.publisher_service.controller;

import com.example.publisher_service.service.MessageSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Autowired
    private MessageSender sender;

    @GetMapping("/send")
    public String sendMessage(@RequestParam String msg) {
        sender.sendToTopic(msg);
        return "Message sent: " + msg;
    }
}