package com.jts.booking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.jts.booking.entity.Property;
import com.jts.booking.entity.User;
import com.jts.booking.entity.booking;
import com.jts.booking.repo.BookingRepo;
import com.jts.booking.repo.LoginRepository;
import com.jts.booking.repo.PropertyRepository;

import java.time.LocalDate;
import java.util.List;;

@Service
public class BookingService {

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private LoginRepository userRepository;

    @Autowired
    private BookingRepo bookingRepository;

 // Create a new booking
    public String createBooking(Long propertyId, Integer userId) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new IllegalArgumentException("Property not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        booking booking = new booking();
        booking.setProperty(property);
        booking.setUser(user);
        booking.setBookingDate(LocalDate.now());
        booking.setStatus("Booked");

        bookingRepository.save(booking);
        return "Booking created successfully";
    }

    // Get all bookings
    public List<booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Get booking by ID
    public booking getBookingById(Long bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));
    }

    // Update booking status
    public String updateBooking(Long bookingId, String newStatus) {
        booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));

        booking.setStatus(newStatus);
        bookingRepository.save(booking);
        return "Booking updated successfully";
    }

    // Delete booking
    public String deleteBooking(Long bookingId) {
        booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));

        bookingRepository.delete(booking);
        return "Booking deleted successfully";
    }
}
