package com.ai.spring_ai_langchain4j.entity;

import lombok.extern.slf4j.Slf4j;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity(name = "Message")
@Slf4j
public class Message {
	
	@Id
    @GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	private String memoryId;
	// Use @Lob to store large text data 
	// it will work for both MySQL and PostgreSQL, and it will automatically choose the appropriate column type 
	// (TEXT for MySQL and TEXT for PostgreSQL) based on the database dialect. This way, you can ensure that your application is 
	// compatible with both databases without needing to specify database-specific column definitions.

	@Column(columnDefinition = "TEXT")  // Specify the column type as TEXT for PostgreSQL
	private String message;

	public Message(String memoryId, String message) {
		super();
		this.memoryId = memoryId;
		this.message = message;
	}
	
	

}
