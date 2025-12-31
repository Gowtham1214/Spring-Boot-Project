package com.flightBooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flightBooking.dto.ResponseStructure;
import com.flightBooking.entity.Passenger;
import com.flightBooking.service.PassengerService;

@RestController
@RequestMapping("/passenger")
public class PassengerController {

	@Autowired
	private PassengerService passengerService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Passenger>> addPassenger(@RequestBody Passenger passenger){
		return passengerService.addPassenger(passenger);
	}
	
	
	@PostMapping("/All")
	public ResponseEntity<ResponseStructure<List<Passenger>>> addAllPassenger(@RequestBody List<Passenger> passenger)
	{
		return passengerService.addAllPassenger(passenger);
	}
	

	@GetMapping
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassenger(@RequestBody List<Passenger> passengers)
	{
		return passengerService.getAllPassenger(passengers);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Passenger>> getPassengerById(@PathVariable Integer id){
		return passengerService.getPassengerById(id);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStructure<Passenger>> updatePassenger( @RequestBody Passenger passenger){
		return passengerService.updatePassenger(passenger);
	}
	
	@GetMapping("/contact/{contactNumber}")
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerByContactNumber(@PathVariable Long contactNumber){
		return passengerService.getPassengerByContactNumber(contactNumber);
	}
	
	 @GetMapping("/page/{page}/{size}/{field}")
	    public ResponseEntity<ResponseStructure<Page<Passenger>>> getPassengerByPaginationAndSorting(@PathVariable int page,@PathVariable int size, @PathVariable String field) {
	        return passengerService.getPassengerByPaginationAndSorting(page, size, field);
	    }
	
}
