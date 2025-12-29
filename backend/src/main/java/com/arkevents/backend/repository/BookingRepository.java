package com.arkevents.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.arkevents.backend.model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    // ✅ Fetch bookings of a particular user
    List<Booking> findByEmail(String email);
}
