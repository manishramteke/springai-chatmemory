package com.example.chatmemory;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatMemoryController {

    private final ChatClient ollamaChatClient;

    public ChatMemoryController(ChatClient.Builder builder, ChatMemory chatMemory) {
        this.ollamaChatClient = builder
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();
    }

    @GetMapping("/ai")
    public ChatResponse chat(@RequestParam String provider, @RequestParam String prompt) {
        return this.ollamaChatClient.prompt()
                .user(prompt)
                .call()
                .chatResponse();
    }

}
