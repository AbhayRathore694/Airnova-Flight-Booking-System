package com.project.Airnova.flight.booking.system.controller;

import com.project.Airnova.flight.booking.system.Entity.Booking;
import com.project.Airnova.flight.booking.system.Repository.BookingRepository;
import com.project.Airnova.flight.booking.system.Service.AuthService;
import com.project.Airnova.flight.booking.system.Service.BookingService;
import com.project.Airnova.flight.booking.system.Service.PdfService;
import com.project.Airnova.flight.booking.system.dto.BookingRequest;
import com.project.Airnova.flight.booking.system.dto.BookingResponse;
import com.project.Airnova.flight.booking.system.dto.LoginRequest;
import com.project.Airnova.flight.booking.system.dto.RegisterRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private PdfService pdfService;

    @Autowired
    private BookingRepository bookingRepository;

    @PostMapping
    public BookingResponse bookFlight(@RequestBody BookingRequest request) {

        return bookingService.bookFlight(
                request.getUserId(),
                request.getFlightId(),
                request.getSeatCount()
        );
    }
    @GetMapping("/user/{userId}")
    public List<Booking> getUserBooking(@PathVariable Long userId){
        return bookingService.getUserBookings(userId);
    }
    @DeleteMapping("/{bookingId}")
    public String cancelBooking(@PathVariable Long bookingId) {

        bookingService.cancelBooking(bookingId);

        return "Booking cancelled successfully";
    }
    @GetMapping("/ticket/{bookingId}")
    public ResponseEntity<byte[]> downloadTicket(
            @PathVariable Long bookingId) {

        Booking booking =
                bookingRepository.findById(bookingId)
                        .orElseThrow();

        byte[] pdf =
                pdfService.generateTicket(booking);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=ticket.pdf"
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }


}
