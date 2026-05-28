package com.jts.booking.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jts.booking.entity.Property;
import com.jts.booking.entity.booking;

public interface BookingRepo extends JpaRepository<booking, Long> {
    boolean existsByProperty(Property property); // Checks if property is already booked
}
