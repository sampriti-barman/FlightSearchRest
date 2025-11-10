package com.flight.booking.searchRest.com.flight.booking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FlightSearchRequestDto {
    private String source;
    private String destination;
    private LocalDate departureDate;
}
