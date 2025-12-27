package com.examly.springapp.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

@Entity
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long bookingid;
    LocalDate checkInDate;
    LocalDate checkOutDate;
    Double totalAmount;
    @ManyToOne
    @JoinColumn(name = "guest_id")
    Guest guest;
    @ManyToOne
    @JoinColumn(name = "room_id")
    Room room;
}
