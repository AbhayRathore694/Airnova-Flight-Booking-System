package com.project.Airnova.flight.booking.system.controller;

import com.project.Airnova.flight.booking.system.Entity.Booking;
import com.project.Airnova.flight.booking.system.Entity.Flight;
import com.project.Airnova.flight.booking.system.Repository.UserRepository;
import com.project.Airnova.flight.booking.system.Service.BookingService;
import com.project.Airnova.flight.booking.system.Service.FlightService;
import com.project.Airnova.flight.booking.system.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private FlightService flightService;

    @Autowired
    private BookingService bookingService;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/flights")
    public Flight addFlight(@RequestBody Flight flight){
        return flightService.addFlight(flight);
    }
    @PutMapping("/flights/{id}")
    public Flight updateFlight(
            @PathVariable Long id,
            @RequestBody Flight flight){
        return flightService.updateFlight(id, flight);
    }
    @DeleteMapping("flights/{id}")
    public String deleteFlight(@PathVariable Long id){
        flightService.deleteFlight(id);
        return "Flight deleted successfully";
    }
    @GetMapping("/bookings")
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }
    @GetMapping("/users")
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }
}
