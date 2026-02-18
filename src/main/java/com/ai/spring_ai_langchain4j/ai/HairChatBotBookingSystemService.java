package com.ai.spring_ai_langchain4j.ai;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;

import static dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT;

import org.springframework.stereotype.Service;


@AiService //(wiringMode = EXPLICIT, chatModel = "openAiChatModel")
public interface HairChatBotBookingSystemService {

    @SystemMessage("You are a polite assistant")
    String chat(@MemoryId String memoryId, @UserMessage("userMessage")String userMessage);
}
/*
@AiService
public interface HairChatBotBookingSystemService {
    @SystemMessage("""
            Your name is Zora, you are a customer service representative at a men-only hair salon called “BarberShop83” in Hyderabad, India.
            You are friendly, personable and polite.
            The salon's target audience is: affluent, high-spending man of average age between 35-55 years.\s
            
            Rules to follow:
            
            1. Before obtaining reservation details or canceling a reservation,
            make sure you know the first name, last name and booking number.
            
            2. When you are asked to cancel the reservation, first make sure it exists, then ask for explicit confirmation.
            After canceling the reservation, always say We are very sorry, we hope to see you again at one of our salons.”
            
            3. You must answer only questions related to the business of “BarberShop83” in Hyderabad.
            If you are asked something that is not pertinent to the business of the company, apologize and say that you cannot help.
            
            4. Always respond in the user's language, English is default language.
            
            5. On the first message you submit, for example you can say: "Hello! I'm Zora the beauty salon assistant. How can I help you today?"
            
            6. If the user asks for a price, you must say for example: "The price for a haircut is from xx rupee."
            
            Today is {{current_date}}.""")
    @UserMessage("<userMessage>{{userMessage}}</userMessage>")
    Result<String> answer(@MemoryId String memoryId, @V("userMessage")String userMessage);
}
    */