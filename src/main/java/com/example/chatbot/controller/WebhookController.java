package com.example.chatbot.controller;

import com.example.chatbot.model.MessageRequest;
import com.example.chatbot.service.ChatService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook")
public class WebhookController {

    private final ChatService chatService;
    private static final Logger logger =  LoggerFactory.getLogger(WebhookController.class);
    
    public WebhookController(ChatService chatService) {
        this.chatService = chatService;
    }
    
    @PostMapping
    public String receiveMessage(@RequestBody MessageRequest request) {
        logger.info("Message from " + request.getSender() + ": {}", request.getMessage());
        return chatService.getReply(request.getMessage());
    }
}