package com.project.Airnova.flight.booking.system.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter

public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private  int id;
    private String flightNumber;
    private String source;
    private String destination;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;

    private double price;
    private int totalSeats;
    private int availableSeats;


}
