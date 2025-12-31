package com.flightBooking.dao;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightBooking.entity.Booking;
import com.flightBooking.entity.BookingStatus;
import com.flightBooking.entity.Passenger;
import com.flightBooking.entity.Payment;
import com.flightBooking.exception.NoRecordAvailableException;
import com.flightBooking.repository.BookRepository;

@Repository
public class BookingDao {

	@Autowired
	private BookRepository bookRepository;
	
	//add Single Booking
	public Booking createBooking(Booking booking) {
		return bookRepository.save(booking);
	}
	
	
	//get all booking
	public List<Booking> getAllBooking() {
		return bookRepository.findAll();
	}
	
	//get Booking by Id
	public Optional<Booking> getBookingById(Integer id) {
		return bookRepository.findById(id);
	}

	// get booking by Flight Id
	public List<Booking> getBookingByFlightId(Integer id){
		return bookRepository.findByFlightId(id);
	}
	
	//get Booking By Date
	
	public List<Booking> getBookingByDate(LocalDateTime date){
		return bookRepository.findByBookingDate(date);
	}

	//get booking by status
	public List<Booking> getBookingByStatus(BookingStatus status){
		return bookRepository.findByStatus(status);
	}
	
	//get all Passengers By Booking
	public List<Passenger> getAllPassengersInABooking(Integer id){
		return bookRepository.getAllPassengersInABooking(id);
	}
	
	// get payment details of a booking
	public List<Payment> getPaymentDetailsOfBooking(Integer id){
		return bookRepository.getPaymentDetailsOfBooking(id);
	}
	
	//update Booking status
	public Booking updateBookingByStatus(Booking booking) {
		return bookRepository.save(booking);
	}
	
	// delete Booking
	
	public void deleteBooking(Integer id) {
		bookRepository.deleteById(id);
	}
	
	//pagination and sorting
	public Page<Booking> getBookingByPagingAndSorting(int pageNumber,int pageSize,String field){
		Page<Booking> booking= bookRepository.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(field).descending()));
		
		if(!booking.isEmpty()) {
			return booking;
		}
		else
			throw new NoRecordAvailableException("No record in DB");
	}
	
}
