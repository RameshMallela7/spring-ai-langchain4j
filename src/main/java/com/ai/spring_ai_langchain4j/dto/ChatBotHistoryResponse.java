package com.ai.spring_ai_langchain4j.dto;

import java.util.List;

public record ChatBotHistoryResponse(String memoryId, List<ChatBotMessage> messages) {


}
