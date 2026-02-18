package com.ai.spring_ai_langchain4j.ai;

import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.ai.spring_ai_langchain4j.entity.Booking;
import com.ai.spring_ai_langchain4j.service.BookingService;

import dev.langchain4j.agent.tool.Tool;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
@Slf4j
public class BookingTools {
	
    private final BookingService bookingService;

    @Tool
    public Booking getBookingDetails(String bookingNumber, String firstName, String lastName) {
        log.info("BookingTools.getBookingDetails called with bookingNumber={}, firstName={}, lastName={}", bookingNumber, firstName, lastName);
        return bookingService.getBookingDetails(bookingNumber, firstName, lastName);
    }

    @Tool
    public void cancelBooking(String bookingNumber, String firstName, String lastName) {
        log.info("BookingTools.cancelBooking called with bookingNumber={}, firstName={}, lastName={}", bookingNumber, firstName, lastName);
        bookingService.cancelBooking(bookingNumber, firstName, lastName);
    }
    
    @Tool
    public Booking createBooking(String firstName, String lastName, String phoneNumber, LocalDateTime bookingTime) {
       log.info("BookingTools.createBooking called with firstName={}, lastName={}, phoneNumber={}, bookingTime={}", firstName, lastName, phoneNumber, bookingTime);
       return bookingService.createBooking(firstName, lastName, phoneNumber, bookingTime);
    }
}