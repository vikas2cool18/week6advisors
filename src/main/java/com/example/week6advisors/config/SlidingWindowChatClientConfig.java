package com.example.week6advisors.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SlidingWindowChatClientConfig {

    @Bean
    @Qualifier("slidingWindowChatMemory")
    public ChatMemory slidingWindowChatMemory() {
        return MessageWindowChatMemory.builder()
                .chatMemoryRepository(new InMemoryChatMemoryRepository())
                .maxMessages(6) // Last 3 exchanges = 6 messages (3 user + 3 assistant)
                .build();
    }

    @Bean
    @Qualifier("slidingWindowChatClient")
    public ChatClient slidingWindowChatClient(
            ChatClient.Builder builder,
            @Qualifier("slidingWindowChatMemory") ChatMemory slidingWindowChatMemory) {
        return builder
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(slidingWindowChatMemory).build())
                .build();
    }

}
