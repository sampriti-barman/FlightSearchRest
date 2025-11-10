package com.flight.booking.searchRest.com.flight.booking.utility;

import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class CacheManagerUtility {

    public String buildKeysForAllFlights(Integer pageNumber, Integer size, String sortBy){
        return "all-" + pageNumber.toString() + "-" + size.toString() + "-" + sortBy;
    }

    public String buildKeysForFlightDetail(Integer pageNumber, Integer size, String sortBy,
                                           String source , String destination , LocalDate departureDate){
        return pageNumber.toString() + "-" + size.toString() + "-" + sortBy + "-" + source +
                "-" + destination + "-" + departureDate.toString();
    }
}
