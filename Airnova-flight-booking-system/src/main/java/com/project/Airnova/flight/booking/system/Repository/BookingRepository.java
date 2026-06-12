package com.project.Airnova.flight.booking.system.Repository;

import com.project.Airnova.flight.booking.system.Entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long>{
    List<Booking> findByUserId(Long userId);
}
