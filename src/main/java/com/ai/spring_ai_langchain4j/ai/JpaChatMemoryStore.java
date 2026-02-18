package com.ai.spring_ai_langchain4j.ai;

import static dev.langchain4j.data.message.ChatMessageDeserializer.messagesFromJson;
import static dev.langchain4j.data.message.ChatMessageSerializer.messagesToJson;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.ai.spring_ai_langchain4j.dao.MessageRepository;
import com.ai.spring_ai_langchain4j.entity.Message;

import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Transactional
@Slf4j
public class JpaChatMemoryStore implements ChatMemoryStore {
	
    private final MessageRepository messageRepository;
    //private final ObjectMapper objectMapper;

    @Override
    public List<ChatMessage> getMessages(Object memoryId) {
        log.info("JpaChatMemoryStore.getMessages called with memoryId={}", memoryId);
        return messagesFromJson(messageRepository.findByMemoryId(memoryId.toString())
                .map( m -> m.getMessage())
                .orElse("[]"));
    }

    @Override
    public void updateMessages(Object memoryId, List<ChatMessage> list) {
        log.info("JpaChatMemoryStore.updateMessages called with memoryId={}", memoryId);
        Optional<Message> message = messageRepository.findByMemoryId(memoryId.toString());
        if (message.isEmpty()) {
            log.debug("No existing message found for memoryId={}, creating new.", memoryId);
            messageRepository.saveAndFlush(new Message(memoryId.toString(), messagesToJson(list)));
        } else {
            log.debug("Updating existing message for memoryId={}", memoryId);
            message.ifPresent(m -> {
                m.setMessage(messagesToJson(list));
                messageRepository.save(m);
            });
        }
    }

	@Override
    public void deleteMessages(Object memoryId) {
        log.info("JpaChatMemoryStore.deleteMessages called with memoryId={}", memoryId);
        messageRepository.deleteByMemoryId(memoryId.toString());
    }
	/*
	public String messagesToJson(List<ChatMessage> list) {
        if (list == null || list.isEmpty()) {
            return "[]";
        }

        try {
            return objectMapper.writeValueAsString(list);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Failed to serialize ChatMessage list to JSON", e);
        }
    }
	
	public List<ChatMessage> messagesFromJson(String json) {
	    if (json == null || json.isBlank()) {
	        return Collections.emptyList();
	    }

	    try {
	        return objectMapper.readValue(
	                json,
	                new TypeReference<List<ChatMessage>>() {}
	        );
	    } catch (Exception e) {
	        throw new IllegalStateException("Failed to deserialize ChatMessage list", e);
	    }
	}
	*/
}
