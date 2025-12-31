package com.flightBooking.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.flightBooking.dao.BookingDao;
import com.flightBooking.dao.FlightDao;
import com.flightBooking.dto.ResponseStructure;
import com.flightBooking.entity.Booking;
import com.flightBooking.entity.BookingStatus;
import com.flightBooking.entity.Flight;
import com.flightBooking.entity.Passenger;
import com.flightBooking.entity.Payment;
import com.flightBooking.exception.IdNotFoundException;
import com.flightBooking.exception.NoRecordAvailableException;

@Service
public class BookingService {
	
	   @Autowired
	   private BookingDao bookingDao;
	   
	   @Autowired
	   private FlightDao flightDao;
	   
	   //add a Booking
	   public ResponseEntity<ResponseStructure<Booking>> createBooking(@RequestBody Booking booking){
		   
		   ResponseStructure<Booking> response=new ResponseStructure<Booking>();
		   

			if (booking.getFlight() == null || booking.getFlight().getId() == null) {
				throw new IdNotFoundException("Flight ID is required to create a booking.");
			}

			Optional<Flight> flightOpt = flightDao.getFlightById(booking.getFlight().getId());
			if (flightOpt.isEmpty()) {
				throw new IdNotFoundException("Flight not found for ID: " + booking.getFlight().getId());
			}

			booking.setFlight(flightOpt.get());

			if (booking.getPassengers() != null && !booking.getPassengers().isEmpty()) {
				for (Passenger passenger : booking.getPassengers()) {
					passenger.setBooking(booking);
				}
			}

			int numberOfPassenger = booking.getPassengers().size();
			double ticketPrice = booking.getFlight().getPrice();
			booking.getPayment().setAmount(numberOfPassenger * ticketPrice);
			booking.getPayment().setPaymentDate(LocalDateTime.now());
			booking.getPayment().setBooking(booking);

			response.setStatus(HttpStatus.CREATED.value());
			response.setMessage("Booking created successfully.");
			response.setData(bookingDao.createBooking(booking));

			return new ResponseEntity<>(response, HttpStatus.CREATED);
		   
	   }
	   
	   public ResponseEntity<ResponseStructure<List<Booking>>> getAllBooking(){
		   ResponseStructure<List<Booking>> response=new ResponseStructure<List<Booking>>();
		   
		   response.setStatus(HttpStatus.FOUND.value());
		   response.setMessage("Booking Created successfully");
		   response.setData(bookingDao.getAllBooking());
		   
		   return new ResponseEntity<ResponseStructure<List<Booking>>>(response,HttpStatus.FOUND);
	   }
	   
	   public ResponseEntity<ResponseStructure<Booking>> getBookingById(@PathVariable Integer id){
		   
		   Optional<Booking> opt=bookingDao.getBookingById(id);
		   ResponseStructure<Booking> response=new ResponseStructure<Booking>();
		   if(opt.isPresent()) {
		   response.setStatus(HttpStatus.FOUND.value());
		   response.setMessage("Booking id "+ id + "fetched successfully ");
		   response.setData(opt.get());
		   
		   return new ResponseEntity<ResponseStructure<Booking>>(response,HttpStatus.FOUND);
		   
	   }
		   else
			   throw new IdNotFoundException("Booking id "+ id + " doesn't exist ");
		   
  }
	   
	   public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlightId(@PathVariable Integer id){
		   
		   List<Booking> booking=bookingDao.getBookingByFlightId(id);
		   ResponseStructure<List<Booking>> response=new ResponseStructure<List<Booking>>();
		   if(!booking.isEmpty()) {
			   response.setStatus(HttpStatus.FOUND.value());
			   response.setMessage(" Booking of Flight id " + id + " retrived successfully");
			   response.setData(booking);
			   
			   return new ResponseEntity<ResponseStructure<List<Booking>>>(response,HttpStatus.FOUND);
		   }
		   else
			   throw new IdNotFoundException(" Booking of Flight id " + id + " doesnot exist");
	   }
	   
	   public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByDate(LocalDateTime date){
		   
		   List<Booking> booking=bookingDao.getBookingByDate(date);
		   ResponseStructure<List<Booking>> response=new ResponseStructure<List<Booking>>();
		   if(!booking.isEmpty()) {
			   response.setStatus(HttpStatus.FOUND.value());
			   response.setMessage(" Booking record with date " + date + " retrived successfully ");
			   response.setData(booking);
			   
			   return new ResponseEntity<ResponseStructure<List<Booking>>>(response,HttpStatus.FOUND);
			   
		   }
		   else
			   throw new NoRecordAvailableException(" Booking record with date " + date + " doesnot exist ");
	   }
	   
	   public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByStatus(BookingStatus status){
		   
		   List<Booking> booking=bookingDao.getBookingByStatus(status);
		   ResponseStructure<List<Booking>> response=new ResponseStructure<List<Booking>>();
		   if(!booking.isEmpty()) {
		   response.setStatus(HttpStatus.FOUND.value());
		   response.setMessage(" Booking Record with status " + status + " retrived successfully ");
		   response.setData(booking);
		   
		   return new ResponseEntity<ResponseStructure<List<Booking>>>(response,HttpStatus.FOUND);
		   
	   }
	   else
		   throw new NoRecordAvailableException(" Booking Record with status " + status + " doesnot exist "); 
	   }
	   
	   public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassengersInABooking(Integer id){
		   List<Passenger> passengers=bookingDao.getAllPassengersInABooking(id);
		   
		   ResponseStructure<List<Passenger>> response=new ResponseStructure<List<Passenger>>();
		   if(!passengers.isEmpty()) {
			   response.setStatus(HttpStatus.FOUND.value());
			   response.setMessage(" Passengers record with Booking id " + id +" retrived successfully ");
			   response.setData(passengers);
			   
			   return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.FOUND);
		   }
		   else
			   throw new NoRecordAvailableException(" Passengers record with Booking id " + id +" doesnot exist ");
	   }
	   
	   public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentDetailsOfBooking(Integer id){
		   
		   List<Payment> payment=bookingDao.getPaymentDetailsOfBooking(id);
		   ResponseStructure<List<Payment>> response=new ResponseStructure<List<Payment>>();
		   if(!payment.isEmpty()) {
			   response.setStatus(HttpStatus.OK.value());
			   response.setMessage(" Payment record with Booking id " + id +" retrived successfully ");
			   response.setData(payment);
			   return new ResponseEntity<ResponseStructure<List<Payment>>>(response,HttpStatus.OK);
		   }
		   else
			   throw new NoRecordAvailableException(" Payment record with Booking id " + id +" doesnot exist");
	   }
	   
	   
	   public ResponseEntity<ResponseStructure<Booking>> updateBookingbyStatus(Integer id,BookingStatus status){
		   
		   if(id == null) {
			   throw new IdNotFoundException("Id must be passed to update the record");
		   }
		   ResponseStructure<Booking> response=new ResponseStructure<Booking>();
		   Optional<Booking> opt=bookingDao.getBookingById(id);
		   if(opt.isPresent()) {
			   Booking booking = opt.get();
			   booking.setStatus(status);
			   response.setStatus(HttpStatus.OK.value());
			   response.setMessage(" Booking status with id : " + id + " updated successfully");
			   response.setData(bookingDao.updateBookingByStatus(booking));
			   
			   return new ResponseEntity<ResponseStructure<Booking>>(response,HttpStatus.OK);
		   }
		   else
			   throw new IdNotFoundException(" Booking status with id : " + id + " doesnot exist ");
	   }
	   
	   
	   

       
	   public ResponseEntity<ResponseStructure<String>> deleteBooking(Integer id){
		   
		   ResponseStructure<String> response=new ResponseStructure<String>();
		   
		   Optional<Booking> opt=bookingDao.getBookingById(id);
		   if(opt.isPresent()) {
			   bookingDao.deleteBooking(id);
			   response.setStatus(HttpStatus.OK.value());
			   response.setMessage(" Booking record deleted ");
			   response.setData("Success");
			   
			   return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
		   }
		   else
			   throw new IdNotFoundException("Booking Id not Found");
	   }
	   
	   
	   
	   
	   public ResponseEntity<ResponseStructure<Page<Booking>>> getBookingByPaginationAndSorting(int pageNumber,int pageSize,String sortBy){
       	
       	Page<Booking> bookingPage = bookingDao.getBookingByPagingAndSorting(pageNumber, pageSize, sortBy);
           ResponseStructure<Page<Booking>> response = new ResponseStructure<>();
           response.setStatus(HttpStatus.OK.value());
           response.setMessage("Flights fetched successfully with pagination and sorting");
           response.setData(bookingPage);
           return new ResponseEntity<>(response, HttpStatus.OK);
       }
	
}
