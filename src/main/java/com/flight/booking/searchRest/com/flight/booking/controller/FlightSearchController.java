package com.flight.booking.searchRest.com.flight.booking.controller;

import com.flight.booking.searchRest.com.flight.booking.dto.FlightSearchRequestDto;
import com.flight.booking.searchRest.com.flight.booking.dto.FlightSearchResponseDto;
import com.flight.booking.searchRest.com.flight.booking.service.FlightSearchService;
import com.flight.booking.searchRest.com.flight.booking.utility.CacheManagerUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flight/")
public class FlightSearchController {

    private FlightSearchService flightSearchService;
    private CacheManagerUtility cacheManagerUtility;

    @Autowired
    FlightSearchController (FlightSearchService flightSearchService, CacheManagerUtility cacheManagerUtility) {
        this.flightSearchService=flightSearchService;
        this.cacheManagerUtility = cacheManagerUtility;
    }

    @GetMapping("getAllFlightDetails")
    public ResponseEntity<?> getAllFlightDetails(@RequestParam(defaultValue = "0") Integer pageNumber,
                                                 @RequestParam(defaultValue = "2")Integer size,
                                                 @RequestParam(defaultValue = "asc")String sortingOrder){

        String key = cacheManagerUtility.buildKeysForAllFlights(pageNumber, size,sortingOrder);
        Sort sortBy = sortingOrder.equalsIgnoreCase("desc") ? Sort.by("departureTime").descending() : Sort.by("departureTime").ascending();
        List<FlightSearchResponseDto> allFlightDetails = flightSearchService.getAllFlightDetails(key, sortBy , pageNumber , size);
        return ResponseEntity.ok(allFlightDetails);
    }


    @GetMapping("getFlightDetail")
    public ResponseEntity<?> getAllFlightDetail(@RequestBody FlightSearchRequestDto flightSearchRequestDto, @RequestParam(defaultValue = "0") Integer pageNumber,
                                                @RequestParam(defaultValue = "2")Integer size,
                                                @RequestParam(defaultValue = "asc")String sortingOrder){
        Sort sortBy = sortingOrder.equalsIgnoreCase("desc") ? Sort.by("departureTime").descending() : Sort.by("departureTime").ascending();
        String key = cacheManagerUtility.buildKeysForFlightDetail(pageNumber, size,sortingOrder , flightSearchRequestDto.getSource(),flightSearchRequestDto.getDestination(),flightSearchRequestDto.getDepartureDate());
        List<FlightSearchResponseDto> flightDetails = flightSearchService.getFlightDetail(flightSearchRequestDto, sortBy , pageNumber , size, key);
        return ResponseEntity.ok(flightDetails);
    }
}
