package com.flight.booking.searchRest.com.flight.booking.repository;

import com.flight.booking.searchRest.com.flight.booking.dto.FlightSearchResponseDto;
import com.flight.booking.searchRest.com.flight.booking.entity.Flights;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface FlightSearchRepository extends JpaRepository<Flights,Long> {

    @Query("select f from Flights f join f.airlines a join f.routes r ")
    public List<Flights> getAllFlightDetails(Pageable pageable);

    @Query("select f from Flights f join f.airlines a join f.routes r where" +
            " (:source is null or r.source=:source) and (:destination is null or r.destination=:destination) " +
            "and FUNCTION('DATE',f.departureTime)=:departureDate")
    public List<Flights> getFlightDetail(@Param("source") String source ,@Param("destination") String destination, LocalDate departureDate,Pageable pageable);
}
