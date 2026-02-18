package com.ai.spring_ai_langchain4j.service;

import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.ai.spring_ai_langchain4j.dao.BookingRepository;
import com.ai.spring_ai_langchain4j.entity.Booking;
import com.ai.spring_ai_langchain4j.exception.BookingNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingService {
    private final BookingRepository bookingRepository;

    public Booking getBookingDetails(String bookingNumber, String firstName, String lastName) {
        log.info("getBookingDetails called with bookingNumber={}, firstName={}, lastName={}", bookingNumber, firstName, lastName);
        try {
            ensureExists(bookingNumber, firstName, lastName);
            Booking booking = bookingRepository.findByBookingNumber(bookingNumber)
                    .orElseThrow(() -> {
                        log.error("Booking not found for bookingNumber={}", bookingNumber);
                        return new BookingNotFoundException(bookingNumber);
                    });
            log.info("Booking found: {}", booking);
            return booking;
        } catch (BookingNotFoundException ex) {
            log.warn("BookingNotFoundException in getBookingDetails: {}", ex.getMessage());
            throw ex;
        } catch (Exception ex) {
            log.error("Unexpected error in getBookingDetails", ex);
            throw ex;
        }
    }

    public void cancelBooking(String bookingNumber, String firstName, String lastName) {
        log.info("cancelBooking called with bookingNumber={}, firstName={}, lastName={}", bookingNumber, firstName, lastName);
        try {
            ensureExists(bookingNumber, firstName, lastName);
            log.info("Booking cancellation validated for bookingNumber={}", bookingNumber);
        } catch (BookingNotFoundException ex) {
            log.warn("BookingNotFoundException in cancelBooking: {}", ex.getMessage());
            throw ex;
        } catch (Exception ex) {
            log.error("Unexpected error in cancelBooking", ex);
            throw ex;
        }
    }

    private void ensureExists(String bookingNumber, String firstName, String lastName) {
        log.debug("ensureExists called with bookingNumber={}, firstName={}, lastName={}", bookingNumber, firstName, lastName);
        Booking booking = bookingRepository.findByBookingNumber(bookingNumber)
                .orElseThrow(() -> {
                    log.error("Booking not found in ensureExists for bookingNumber={}", bookingNumber);
                    return new BookingNotFoundException(bookingNumber);
                });
        if (booking == null) {
            log.error("Booking is null after repository lookup for bookingNumber={}", bookingNumber);
            throw new BookingNotFoundException(bookingNumber);
        }

        if (!booking.getFirstName().equals(firstName)) {
            log.error("First name mismatch for bookingNumber={}, expected={}, actual={}", bookingNumber, firstName, booking.getFirstName());
            throw new BookingNotFoundException(bookingNumber,"First name does not match");
        }
        if (!booking.getLastName().equals(lastName)) {
            log.error("Last name mismatch for bookingNumber={}, expected={}, actual={}", bookingNumber, lastName, booking.getLastName());
            throw new BookingNotFoundException(bookingNumber,"Last name does not match");
        }
        log.debug("Booking exists and matches for bookingNumber={}", bookingNumber);
    }

    public Booking createBooking(String firstName, String lastName, String phoneNumber, LocalDateTime bookingDate) {
        log.info("createBooking called with firstName={}, lastName={}, phoneNumber={}, bookingDate={}", firstName, lastName, phoneNumber, bookingDate);
        try {
            boolean exist = bookingRepository.existsByBookingDate(bookingDate);
            if (exist) {
                log.warn("Booking already exists for bookingDate={}", bookingDate);
                throw new BookingNotFoundException(bookingDate);
            }
            Booking booking = new Booking();
            booking.setFirstName(firstName);
            booking.setLastName(lastName);
            booking.setPhoneNumber(phoneNumber);
            booking.setBookingDate(bookingDate);
            Booking saved = bookingRepository.save(booking);
            log.info("Booking created and saved: {}", saved);
            return saved;
        } catch (BookingNotFoundException ex) {
            log.warn("BookingNotFoundException in createBooking: {}", ex.getMessage());
            throw ex;
        } catch (Exception ex) {
            log.error("Unexpected error in createBooking", ex);
            throw ex;
        }
    }
}
