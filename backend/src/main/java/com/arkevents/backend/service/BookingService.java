package com.arkevents.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.arkevents.backend.model.Booking;
import com.arkevents.backend.repository.BookingRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    // ✅ SAVE NEW BOOKING (USER SIDE)
    public Booking saveBooking(Booking booking) {
        booking.setStatus("PENDING");   // default status
        return bookingRepository.save(booking);
    }

    // ✅ GET BOOKINGS BY USER EMAIL
    public List<Booking> getBookingsByEmail(String email) {
        return bookingRepository.findByEmail(email);
    }
}
