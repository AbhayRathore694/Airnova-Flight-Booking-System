package com.project.Airnova.flight.booking.system.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class BookingResponse {

    private Long bookingId;
    private String flightNumber;
    private String source;
    private String destination;
    private int seatCount;
    private LocalDateTime bookingDate;
    private String status;

}