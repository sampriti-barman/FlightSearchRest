package com.flight.booking.searchRest.com.flight.booking.service;

import com.flight.booking.searchRest.com.flight.booking.dto.FlightSearchRequestDto;
import com.flight.booking.searchRest.com.flight.booking.dto.FlightSearchResponseDto;
import com.flight.booking.searchRest.com.flight.booking.entity.Flights;
import com.flight.booking.searchRest.com.flight.booking.repository.FlightSearchRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.jws.WebParam;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class FlightSearchService {


    private FlightSearchRepository flightSearchRepository;





    @Autowired
    public FlightSearchService(FlightSearchRepository flightSearchRepository){
        this.flightSearchRepository=flightSearchRepository;
    }

    @Cacheable(value = "allFlightDetails" ,  key="#cacheKey")
    @RateLimiter(name="flightSearchService", fallbackMethod = "fallBackOfFlightDetail")
    public List<FlightSearchResponseDto> getAllFlightDetails(String cacheKey , Sort sortingOrder, Integer pageNumber,Integer pageSize){

        Pageable pageable = PageRequest.of(pageNumber , pageSize , sortingOrder);
        List<Flights> flightDetails = flightSearchRepository.getAllFlightDetails(pageable);
        List<FlightSearchResponseDto> flightDetailsResponseList = new ArrayList<>();
        ModelMapper modelMapper = new ModelMapper();
        flightDetails.forEach(flights -> {
            FlightSearchResponseDto flightSearchResponseDto = new FlightSearchResponseDto();
            modelMapper.map(flights,flightSearchResponseDto);
            flightSearchResponseDto.setAirlineName(flights.getAirlines().getName());
            flightSearchResponseDto.setSource(flights.getRoutes().getSource());
            flightSearchResponseDto.setDestination(flights.getRoutes().getDestination());
            flightDetailsResponseList.add(flightSearchResponseDto);
        });
        return flightDetailsResponseList;
    }

    @Cacheable(value = "flightDetail", key="#caheKey")
    public List<FlightSearchResponseDto> getFlightDetail(FlightSearchRequestDto flightSearchRequestDto, Sort sortingOrder, Integer pageNumber,Integer pageSize, String cacheKey) {

        Pageable pageable = PageRequest.of(pageNumber , pageSize , sortingOrder);
        List<Flights> flightDetailList = flightSearchRepository.getFlightDetail(flightSearchRequestDto.getSource(), flightSearchRequestDto.getDestination(),
                flightSearchRequestDto.getDepartureDate() , pageable);
        List<FlightSearchResponseDto> flightDetailsResponseList = new ArrayList<>();
        ModelMapper modelMapper = new ModelMapper();
        flightDetailList.forEach(flightDetail -> {
            FlightSearchResponseDto flightSearchResponseDto = new FlightSearchResponseDto();
            modelMapper.map(flightDetail, flightSearchResponseDto);
            flightSearchResponseDto.setAirlineName(flightDetail.getAirlines().getName());
            flightSearchResponseDto.setSource(flightDetail.getRoutes().getSource());
            flightSearchResponseDto.setDestination(flightDetail.getRoutes().getDestination());
            flightDetailsResponseList.add(flightSearchResponseDto);
        });
        return flightDetailsResponseList;
    }

    public List<FlightSearchResponseDto> fallBackOfFlightDetail(Exception exe){
            System.out.println("withing fallback.....................");
            FlightSearchResponseDto flightSearchResponseDto = new FlightSearchResponseDto();
            flightSearchResponseDto.setMessage("We are experience some issue , please try again later");
            return Arrays.asList(flightSearchResponseDto);
    }
}
