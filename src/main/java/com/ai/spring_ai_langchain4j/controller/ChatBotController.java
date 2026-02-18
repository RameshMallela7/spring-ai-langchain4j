package com.ai.spring_ai_langchain4j.controller;

import lombok.extern.slf4j.Slf4j;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ai.spring_ai_langchain4j.ai.HairChatBotBookingSystemService;
import com.ai.spring_ai_langchain4j.dto.ChatBotRequest;
import com.ai.spring_ai_langchain4j.dto.ChatBotResponse;

import dev.langchain4j.service.Result;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@Slf4j
public class ChatBotController {
	
    private final HairChatBotBookingSystemService chatBotAgent;

    @PostMapping(value = "/chatbot/message", produces = "application/json", consumes = "application/json")
    public String message(@RequestBody ChatBotRequest request) {
        log.info("ChatBotController.message called with memoryId={}, message={}", request.memoryId(), request.message());
        //Result<String> answer = chatBotAgent.answer(request.memoryId(), request.message());
        
        String response =  chatBotAgent.chat(request.memoryId(), request.message());
        log.info("ChatBotController received response: {}", response);
        return response;
        //log.info("ChatBotController received answer: {}", answer.content());
        //return ResponseEntity.ok(new ChatBotResponse(request.memoryId(), answer.content()));
    }

}
