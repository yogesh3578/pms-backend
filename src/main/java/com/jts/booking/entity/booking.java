package com.jts.booking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "booking")
public class booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id")
    private Long bookingId;

    @ManyToOne
    @JoinColumn(name = "property_id", nullable = false) // FK to property table
    private Property property;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false) // FK to user table
    private User user;

    @Column(name = "booking_date")
    private LocalDate bookingDate;

    @Column(name = "status")
    private String status;  // Example values: "Booked", "Cancelled"
}
