package com.flightBooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightBooking.entity.Flight;
import com.flightBooking.exception.NoRecordAvailableException;
import com.flightBooking.repository.FlightRepository;



@Repository
public class FlightDao {
	
	@Autowired
	private FlightRepository flightRepository;
	
	public Flight addFlight(Flight flight) {
		return flightRepository.save(flight);
	}

	public List<Flight> addFlights(List<Flight> flights) {
		return flightRepository.saveAll(flights);
	}

	public List<Flight> getAllFlights(List<Flight> flight){
		return flightRepository.findAll();
	}
	
	public Optional<Flight> getFlightById(Integer id){
		return flightRepository.findById(id);
	}
	
	public List<Flight> getFlightBySourceAndDestination(String source,String destination){
		return flightRepository.findBySourceAndDestination(source, destination);
	}
	
	public List<Flight> getFlightByAirline(String airline){
		return flightRepository.findByAirline(airline);
	}
	
	public Flight updateFlight(Flight flight){
		return flightRepository.save(flight);
	}
	
	public void deleteFlight(Integer id) {
		 flightRepository.deleteById(id);
	}
	
	public Page<Flight> getFlightByPagingAndSorting(int pageNumber,int pageSize,String field){
		Page<Flight> flight= flightRepository.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(field).descending()));
		
		if(!flight.isEmpty()) {
			return flight;
		}
		else
			throw new NoRecordAvailableException("No record in DB");
	}
}
