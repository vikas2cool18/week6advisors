package com.example.week6advisors.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.memory.repository.jdbc.JdbcChatMemoryRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PersistentChatClientConfig {

    @Bean
    @Qualifier("persistentChatMemory")
    public ChatMemory persistentChatMemory(JdbcChatMemoryRepository jdbcChatMemoryRepository) {
        return MessageWindowChatMemory.builder()
                .chatMemoryRepository(jdbcChatMemoryRepository)
                .build();
    }

    @Bean
    @Qualifier("persistentChatClient")
    public ChatClient persistentChatClient(
            ChatClient.Builder builder,
            @Qualifier("persistentChatMemory") ChatMemory persistentChatMemory) {
        return builder
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(persistentChatMemory).build())
                .build();
    }

}
