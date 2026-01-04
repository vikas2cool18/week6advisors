package com.example.week6advisors.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.week6advisors.model.ChatRequest;

@RestController
@RequestMapping("/elephant")
public class ElephantBotController {

    private final ChatClient chatClient;

    public ElephantBotController(@Qualifier("chatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @PostMapping("/chat")
    public String chat(@RequestBody ChatRequest request) {
        System.out.println("Received message: " + request.message());

        return chatClient.prompt()
                .user(request.message())
                .call()
                .content();
    }

}
