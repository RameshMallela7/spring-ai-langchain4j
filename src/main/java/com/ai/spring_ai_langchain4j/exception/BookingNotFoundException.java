package com.ai.spring_ai_langchain4j.exception;

import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;

@Slf4j
public class BookingNotFoundException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5821017880684188968L;

	public BookingNotFoundException(String bookingNumber) {
		super("Booking not found with booking number: " + bookingNumber);
	}
	
	public BookingNotFoundException(String bookingNumber, String message) {
        super(message + bookingNumber);
    }

	public BookingNotFoundException(LocalDateTime bookingDate) {
		super("Booking dont exists after data : " + bookingDate.toString());
	}
}
