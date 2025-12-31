package com.flightBooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flightBooking.dto.ResponseStructure;
import com.flightBooking.entity.Flight;
import com.flightBooking.service.FlightService;

@RestController
@RequestMapping("/flight")
public class FlightController {

	@Autowired
	private FlightService flightService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Flight>> addFlight(@RequestBody Flight flight){
		return flightService.addFlight(flight);
	}
	
	@PostMapping("/all")
	public ResponseEntity<ResponseStructure<List<Flight>>> addFlights(@RequestBody List<Flight> flight){
		return flightService.addFlights(flight);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlights(@RequestBody List<Flight> flight){
		return flightService.getAllFlights(flight);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(@PathVariable Integer id){
		return flightService.getFlightById(id);
	}
	
	@GetMapping("/{source}/{destination}")
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightBySourceAndDestination(@PathVariable String source,@PathVariable String destination){
		return flightService.getFightBySourceAndDestination(source, destination);
	}
	
	@GetMapping("/airline/{airline}")
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightByAirline(@PathVariable String airline){
		return flightService.getFlightByAirline(airline);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStructure<Flight>> updateFlight(@RequestBody Flight flight){
		return flightService.updateFlight(flight);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteFlight( @PathVariable Integer id){
		return flightService.deleteFlight(id);
	}
	
	 //get flights by pagination and sorting
    @GetMapping("/page/{page}/{size}/{field}")
    public ResponseEntity<ResponseStructure<Page<Flight>>> getFlightsByPaginationAndSorting(@PathVariable int page,@PathVariable int size, @PathVariable String field) {
        return flightService.getFlightsByPaginationAndSorting(page, size, field);
    }

}
