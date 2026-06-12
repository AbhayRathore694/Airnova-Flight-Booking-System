package com.project.Airnova.flight.booking.system.Service;

import com.project.Airnova.flight.booking.system.Entity.Booking;
import com.project.Airnova.flight.booking.system.dto.BookingResponse;

import java.util.List;

public interface BookingService {
    BookingResponse bookFlight(Long userId, Long flightId, int seatCount);

    List<Booking> getUserBookings(Long userId);

    void cancelBooking(Long bookingId);

    List<Booking> getAllBookings();
}
