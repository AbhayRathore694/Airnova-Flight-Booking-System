package com.project.Airnova.flight.booking.system.Service;

import com.project.Airnova.flight.booking.system.Entity.Flight;
import com.project.Airnova.flight.booking.system.Repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightServiceImpl implements FlightService {
    @Autowired
    private FlightRepository flightRepository;

    @Override
    public List<Flight> getAllFlights() {

        return flightRepository.findAll();

    }

    @Override
    public List<Flight> searchFlights(String source, String destination) {
        return flightRepository.findBySourceAndDestination(source, destination);
    }

    @Override
    public Flight addFlight(Flight flight) {

        flight.setAvailableSeats(flight.getTotalSeats());

        return flightRepository.save(flight);

    }


    @Override
    public Flight updateFlight(Long id, Flight flight) {

        Flight existing = flightRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        // Flight Details
        existing.setFlightNumber(flight.getFlightNumber());
        existing.setSource(flight.getSource());
        existing.setDestination(flight.getDestination());

        // Date & Time
        existing.setDepartureTime(flight.getDepartureTime());
        existing.setArrivalTime(flight.getArrivalTime());

        // Price
        existing.setPrice(flight.getPrice());

        // Seats
        existing.setTotalSeats(flight.getTotalSeats());
        existing.setAvailableSeats(flight.getAvailableSeats());

        return flightRepository.save(existing);
    }

    @Override
    public void deleteFlight(Long id) {
        flightRepository.deleteById(id);


    }
    @Override
    public Flight getFlightById(Long id){
        return flightRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found"));

    }

}
