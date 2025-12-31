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

import com.flightBooking.dao.FlightDao;
import com.flightBooking.dto.ResponseStructure;
import com.flightBooking.entity.Flight;
import com.flightBooking.exception.IdNotFoundException;
import com.flightBooking.exception.NoRecordAvailableException;


@Service
public class FlightService {
	
	@Autowired
	private FlightDao flightDao;
	
	public ResponseEntity<ResponseStructure<Flight>> addFlight(@RequestBody Flight flight){
		
		ResponseStructure<Flight> response=new ResponseStructure<Flight>();
		response.setStatus(HttpStatus.CREATED.value());
		response.setMessage("Flight record saved");
		response.setData(flightDao.addFlight(flight));
		
		return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> addFlights(@RequestBody List<Flight> flights){
		
		ResponseStructure<List<Flight>> response=new ResponseStructure<List<Flight>>();
		response.setStatus(HttpStatus.CREATED.value());
		response.setMessage("Flight record saved");
		response.setData(flightDao.addFlights(flights));
		
		return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlights(@RequestBody List<Flight> flight){
		
		ResponseStructure<List<Flight>> response=new ResponseStructure<List<Flight>>();
		response.setStatus(HttpStatus.FOUND.value());
		response.setMessage(" All Flight records are retrived");
		response.setData(flightDao.getAllFlights(flight));
		
		return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.FOUND);
	}
	
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(@PathVariable Integer id){
		Optional<Flight> opt=flightDao.getFlightById(id);
		
		ResponseStructure<Flight> response=new ResponseStructure<Flight>();
		if(opt.isPresent()) {
		response.setStatus(HttpStatus.FOUND.value());
		response.setMessage("Flight record is retrived");
		response.setData(opt.get());
		return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.FOUND);
	}
		else
			throw new IdNotFoundException(" Flight record with id " + id + "doesnot exist");
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getFightBySourceAndDestination(@PathVariable String source,@PathVariable String destination){
		
		List<Flight> flight=flightDao.getFlightBySourceAndDestination(source, destination);
		
		ResponseStructure<List<Flight>> response=new ResponseStructure<List<Flight>>();
		if(!flight.isEmpty()) {
			response.setStatus(HttpStatus.OK.value());
			response.setMessage("Flight record with source " + source + "and destination" + destination + " fetched successfully");
			response.setData(flight);
			
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.OK);
		}
		else
			throw new NoRecordAvailableException("Flight record with source " + source + "and destination" + destination + " doesnot exist");
			
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightByAirline(@PathVariable String airline){
		
		List<Flight> flight=flightDao.getFlightByAirline(airline);
		
		ResponseStructure<List<Flight>> response=new ResponseStructure<List<Flight>>();
		if(!flight.isEmpty()) {
			response.setStatus(HttpStatus.OK.value());
			response.setMessage("Flight record with airline " + airline + " retrived successfully");
			response.setData(flight);
			
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.OK);
		}
		else
			
			throw new NoRecordAvailableException("Flight record with airline " + airline + " doesnot exist");
	}
	
	public ResponseEntity<ResponseStructure<Flight>> updateFlight(@RequestBody Flight flight){
		
		ResponseStructure<Flight> response=new ResponseStructure<Flight>();
		if(flight.getId()==null)
			throw new IdNotFoundException("Id must be passed to update");
		
		Optional<Flight> opt=flightDao.getFlightById(flight.getId());
		if(opt.isPresent()) {
			response.setStatus(HttpStatus.OK.value());
			response.setMessage(" Flight record updated");
			response.setData(flightDao.updateFlight(flight));
			return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.OK);
			}else 
				
				throw new IdNotFoundException("Book record with id "+ flight.getId() +" does not exist");
	}
	
        public ResponseEntity<ResponseStructure<String>> deleteFlight( Integer id){
		
		ResponseStructure<String> response=new ResponseStructure<String>();
		
		Optional<Flight> opt=flightDao.getFlightById(id);
		if(opt.isPresent()) {
			flightDao.deleteFlight(id);
			response.setStatus(HttpStatus.OK.value());
			response.setMessage(" Flight record deleted");
			response.setData("Success");
			return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);				
	}
		else
			throw new IdNotFoundException("Flight Id not Found");
	
        }
        
        public ResponseEntity<ResponseStructure<Page<Flight>>> getFlightsByPaginationAndSorting(int pageNumber,int pageSize,String sortBy){
        	
        	Page<Flight> flightsPage = flightDao.getFlightByPagingAndSorting(pageNumber, pageSize, sortBy);
            ResponseStructure<Page<Flight>> response = new ResponseStructure<>();
            response.setStatus(HttpStatus.OK.value());
            response.setMessage("Flights fetched successfully with pagination and sorting");
            response.setData(flightsPage);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
	

}
