package com.ai.spring_ai_langchain4j;

import lombok.extern.slf4j.Slf4j;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Slf4j
public class SpringAiLangchain4jApplication {

	public static void main(String[] args) {
 	log.info("Starting SpringAiLangchain4jApplication...");
 	SpringApplication.run(SpringAiLangchain4jApplication.class, args);
 	log.info("SpringAiLangchain4jApplication started.");
	}

}
