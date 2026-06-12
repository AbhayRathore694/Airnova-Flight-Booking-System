package com.project.Airnova.flight.booking.system.Service;

import com.project.Airnova.flight.booking.system.Entity.Booking;
import com.project.Airnova.flight.booking.system.Entity.Flight;
import com.project.Airnova.flight.booking.system.Entity.User;
import com.project.Airnova.flight.booking.system.Repository.BookingRepository;
import com.project.Airnova.flight.booking.system.Repository.FlightRepository;
import com.project.Airnova.flight.booking.system.Repository.UserRepository;

import com.project.Airnova.flight.booking.system.dto.BookingResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmailService emailService;

    @Override
    public BookingResponse bookFlight(Long userId, Long flightId, int seatCount) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        if (flight.getAvailableSeats() < seatCount) {
            throw new RuntimeException("Not enough seats available");
        }

        // Update seats
        flight.setAvailableSeats(flight.getAvailableSeats() - seatCount);
        flightRepository.save(flight);

        // Save booking
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setFlight(flight);
        booking.setSeatCount(seatCount);
        booking.setBookingDate(LocalDateTime.now());
        booking.setStatus("CONFIRMED");

        bookingRepository.save(booking);

        // ✈️ Send Email Notification
        emailService.sendBookingMail(
                user.getEmail(),
                user.getUsername(),
                flight.getFlightNumber(),
                flight.getSource(),
                flight.getDestination(),
                flight.getDepartureTime().toLocalTime().toString(),
                flight.getArrivalTime().toLocalTime().toString(),
                seatCount
        );

        BookingResponse response = new BookingResponse();
        response.setBookingId(booking.getId());
        response.setFlightNumber(flight.getFlightNumber());
        response.setSource(flight.getSource());
        response.setDestination(flight.getDestination());
        response.setSeatCount(booking.getSeatCount());
        response.setBookingDate(booking.getBookingDate());
        response.setStatus(booking.getStatus());

        return response;
    }
    @Override
    public List<Booking> getAllBookings(){
        return bookingRepository.findAll();
    }
    @Override
    public List<Booking> getUserBookings(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    @Override
    public void cancelBooking(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Flight flight = booking.getFlight();

        // restore seats
        flight.setAvailableSeats(flight.getAvailableSeats() + booking.getSeatCount());

        flightRepository.save(flight);

        bookingRepository.deleteById(bookingId);
    }
}