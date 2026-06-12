package com.project.Airnova.flight.booking.system.Entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private int seatCount;
    private LocalDateTime bookingDate;
    private String Status;

    @ManyToOne
    private User user;
    @ManyToOne
    private Flight flight;
}
