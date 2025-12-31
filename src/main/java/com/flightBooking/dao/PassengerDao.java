package com.flightBooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightBooking.entity.Passenger;
import com.flightBooking.exception.NoRecordAvailableException;
import com.flightBooking.repository.PassengerRepository;
@Repository
public class PassengerDao {

	@Autowired
	private PassengerRepository passengerRepository;
	
	public Passenger addPassenger(Passenger passenger) {
		return passengerRepository.save(passenger);
	}
	
	public List<Passenger> addAllPassengers(List<Passenger> passengers) {
		return passengerRepository.saveAll(passengers);
	}
	
	public List<Passenger> getAllPassenger(List<Passenger> passengers){
		return passengerRepository.findAll();
	}
	
	public Optional<Passenger> getPassengerById(Integer id){
		return passengerRepository.findById(id);
	}
	
	public Passenger updatePassenger(Passenger passenger) {
		return passengerRepository.save(passenger);
	}
	
	public List<Passenger> getPassengerByContactNumber(Long contactNumber){
		return passengerRepository.findByContactNumber(contactNumber);
	}
	
	public Page<Passenger> getPassengerByPagingAndSorting(int pageNumber,int pageSize,String field){
		Page<Passenger> passenger= passengerRepository.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(field).descending()));
		
		if(!passenger.isEmpty()) {
			return passenger;
		}
		else
			throw new NoRecordAvailableException("No record in DB");
	}
}
