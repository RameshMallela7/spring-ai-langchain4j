package com.ai.spring_ai_langchain4j.dao;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ai.spring_ai_langchain4j.entity.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, UUID> {

	Optional<Booking> findByBookingNumber(String bookingNumber);

	boolean existsByBookingDate(LocalDateTime bookingDate);

}
