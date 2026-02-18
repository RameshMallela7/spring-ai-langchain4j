package com.ai.spring_ai_langchain4j.dao;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ai.spring_ai_langchain4j.entity.Message;

@Repository
public interface MessageRepository extends JpaRepository<Message, UUID> {

    @Query("SELECT m FROM Message m WHERE m.memoryId = :memoryId")
    Optional<Message> findByMemoryId(String memoryId);

    @Query("DELETE FROM Message m WHERE m.memoryId = :memoryId")
    void deleteByMemoryId(String memoryId);

}
