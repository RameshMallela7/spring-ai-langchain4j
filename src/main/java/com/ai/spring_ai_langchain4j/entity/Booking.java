package com.ai.spring_ai_langchain4j.entity;

import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "Booking")
@Slf4j
public class Booking {

	@Id
    @GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	@Column(name = "booking_date", nullable = false)
    private LocalDateTime bookingDate;
    @Column(name = "booking_number", nullable = false)
    private String bookingNumber;
    @Column(name = "first_name", nullable = false)
    private String firstName;
    @Column(name = "last_name", nullable = false)
    private String lastName;
    @Column(name = "phone_number")
    private String phoneNumber;
    
    @PrePersist
    private void ensureBookingNumber() {
        if (bookingNumber == null) {
            bookingNumber = String.format("B%04d", UUID.randomUUID().hashCode() & Integer.MAX_VALUE);
        }
    }

	public Booking(LocalDateTime bookingDate, String bookingNumber, String firstName, String lastName,
			String phoneNumber) {
		super();
		this.bookingDate = bookingDate;
		this.bookingNumber = bookingNumber;
		this.firstName = firstName;
		this.lastName = lastName;
		this.phoneNumber = phoneNumber;
	}
    
    
}
