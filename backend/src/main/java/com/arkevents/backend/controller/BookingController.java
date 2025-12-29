package com.arkevents.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.arkevents.backend.model.Booking;
import com.arkevents.backend.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // ✅ CREATE BOOKING
    @PostMapping("/create")
    public Booking createBooking(@RequestBody Booking booking) {
        return bookingService.saveBooking(booking);
    }

    // ✅ GET BOOKINGS BY USER EMAIL
    @GetMapping("/user/{email}")
    public List<Booking> getBookingsByUser(@PathVariable String email) {
        return bookingService.getBookingsByEmail(email);
    }
}
