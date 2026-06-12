package com.project.Airnova.flight.booking.system.Service;

import com.project.Airnova.flight.booking.system.Entity.Flight;

import java.util.List;

public interface FlightService {

    List<Flight> getAllFlights();

    List<Flight> searchFlights(String source, String destination);

    Flight addFlight(Flight flight);

    Flight updateFlight(Long id, Flight flight);

    void deleteFlight(Long id);

    Flight getFlightById(Long id);
}