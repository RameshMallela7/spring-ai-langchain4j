package com.ai.spring_ai_langchain4j.controller;

import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ai.spring_ai_langchain4j.dao.MessageRepository;
import com.ai.spring_ai_langchain4j.dto.ChatBotHistoryResponse;
import com.ai.spring_ai_langchain4j.dto.ChatBotMessage;
import com.ai.spring_ai_langchain4j.entity.Message;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@Slf4j
public class ChatHistoryController {
    private final MessageRepository messageRepository;

    @GetMapping(value = "/message/history", produces = "application/json")
    public ResponseEntity<ChatBotHistoryResponse> message(@RequestParam String memoryId) {
        log.info("ChatHistoryController.message called with memoryId={}", memoryId);
        Optional<Message> messages = messageRepository.findByMemoryId(memoryId);
        if (messages.isEmpty()) {
            log.warn("No chat history found for memoryId={}", memoryId);
            return ResponseEntity.notFound().build();
        }
        List<ChatBotMessage> list = new ArrayList<>();
        
        messages.ifPresent(mes ->{
            log.debug("Chat history found for memoryId={}", memoryId);
        	ChatBotMessage chatBotMessage = new ChatBotMessage(mes.getMemoryId(), mes.getMessage());
        	list.add(chatBotMessage);
        });
        ChatBotHistoryResponse response = new ChatBotHistoryResponse(memoryId,list);
        log.info("Returning chat history response for memoryId={}", memoryId);
        return ResponseEntity.ok(response);
    }
}
