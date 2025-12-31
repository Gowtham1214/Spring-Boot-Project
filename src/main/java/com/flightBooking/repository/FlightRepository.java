package com.flightBooking.repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flightBooking.entity.Flight;

public interface FlightRepository extends JpaRepository<Flight, Integer> {

	//fetch a record by source and destination
	List<Flight> findBySourceAndDestination(String source,String destination);
	
	//fetch a record by airline
	List<Flight> findByAirline(String airline);

}
