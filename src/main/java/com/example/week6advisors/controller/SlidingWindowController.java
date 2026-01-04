package com.example.week6advisors.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.week6advisors.model.ChatRequest;

@RestController
@RequestMapping("/sliding-window")
public class SlidingWindowController {

    private final ChatClient slidingWindowChatClient;

    public SlidingWindowController(@Qualifier("slidingWindowChatClient") ChatClient slidingWindowChatClient) {
        this.slidingWindowChatClient = slidingWindowChatClient;
    }

    @PostMapping("/chat")
    public String chat(
            @RequestHeader("userId") String userId,
            @RequestBody ChatRequest request) {

        System.out.println("Sliding Window - User: " + userId + " - Message: " + request.message());

        return slidingWindowChatClient.prompt()
                .user(request.message())
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, userId))
                .call()
                .content();
    }

}
