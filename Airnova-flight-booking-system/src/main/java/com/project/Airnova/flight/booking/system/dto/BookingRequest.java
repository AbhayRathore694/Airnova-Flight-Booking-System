package com.project.Airnova.flight.booking.system.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingRequest {
    private Long userId;
    private Long flightId;
    private int seatCount;
}
