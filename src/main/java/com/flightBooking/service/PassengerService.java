package com.flightBooking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.flightBooking.dao.PassengerDao;
import com.flightBooking.dto.ResponseStructure;
import com.flightBooking.entity.Passenger;
import com.flightBooking.exception.IdNotFoundException;
import com.flightBooking.exception.NoRecordAvailableException;

@Service
public class PassengerService {

	@Autowired
	private PassengerDao passengerDao;
	
	public ResponseEntity<ResponseStructure<Passenger>> addPassenger(@RequestBody Passenger passenger){
		
		ResponseStructure<Passenger> response=new ResponseStructure<Passenger>();
		response.setStatus(HttpStatus.CREATED.value());
		response.setMessage(" Passenger record added");
		response.setData(passengerDao.addPassenger(passenger));
		
		return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.OK);
	}
	
	
	public ResponseEntity<ResponseStructure<List<Passenger>>> addAllPassenger(List<Passenger> passengers)
	{
		ResponseStructure<List<Passenger>> response = new ResponseStructure<List<Passenger>>();
		
		response.setStatus(HttpStatus.CREATED.value());
		response.setMessage("Record Added");
		response.setData(passengerDao.addAllPassengers(passengers));
		return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.CREATED);
	}
	
	
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassenger(List<Passenger> passengers){
		
		ResponseStructure<List<Passenger>> response=new ResponseStructure<List<Passenger>>();
		response.setStatus(HttpStatus.OK.value());
		response.setMessage(" Passenger record fetched successfully");
		response.setData( passengerDao.getAllPassenger(passengers));
		return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Passenger>> getPassengerById( @PathVariable Integer id){
		Optional<Passenger> opt=passengerDao.getPassengerById(id);
		ResponseStructure<Passenger> response=new ResponseStructure<Passenger>();
		if(opt.isPresent()) {
			response.setStatus(HttpStatus.OK.value());
			response.setMessage(" Passenger record with id " + id + " retrived successfully");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.OK);
		}
		else
			throw new IdNotFoundException(" Passenger record with id " + id + " doesnot exist ");
	}
	
	public ResponseEntity<ResponseStructure<Passenger>> updatePassenger(Passenger passenger){
		ResponseStructure<Passenger> response=new ResponseStructure<Passenger>();
		if(passenger.getId()==null) {
			throw new IdNotFoundException(" id must be passed to update");
		}
		
		Optional<Passenger> opt=passengerDao.getPassengerById(passenger.getId());
		if(opt.isPresent()) {
			response.setStatus(HttpStatus.OK.value());
			response.setMessage(" Passenger record with id " + passenger.getId() + " updated successfully ");
			response.setData(passengerDao.updatePassenger(passenger));
			
			return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.OK);
		}
		else
			throw new IdNotFoundException(" Passenger record with id " + passenger.getId() + " doesn't exist ");
		
	}
	
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerByContactNumber(@PathVariable Long contactNumber){
		List<Passenger> passenger=passengerDao.getPassengerByContactNumber(contactNumber);
		
		ResponseStructure<List<Passenger>> response=new ResponseStructure<List<Passenger>>();
		if(!passenger.isEmpty()) {
			response.setStatus(HttpStatus.FOUND.value());
			response.setMessage(" Passenger record with ContactNumber " + contactNumber + " fetched successfully ");
			response.setData(passenger);
			
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.FOUND);
		}
		else
			throw new NoRecordAvailableException(" Passenger record with ContactNumber " + contactNumber + " doesn't exist ");
	}
	
	public ResponseEntity<ResponseStructure<Page<Passenger>>> getPassengerByPaginationAndSorting(int pageNumber,int pageSize,String sortBy){
		Page<Passenger> passengerPage = passengerDao.getPassengerByPagingAndSorting(pageNumber, pageSize, sortBy);
        ResponseStructure<Page<Passenger>> response = new ResponseStructure<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Passenger fetched successfully with pagination and sorting");
        response.setData(passengerPage);
        return new ResponseEntity<>(response, HttpStatus.OK);
	}
}
