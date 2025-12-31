package com.flightBooking.repository;


import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.flightBooking.entity.Booking;
import com.flightBooking.entity.BookingStatus;
import com.flightBooking.entity.Passenger;
import com.flightBooking.entity.Payment;


public interface BookRepository extends JpaRepository<Booking, Integer> {

	List<Booking> findByFlightId(Integer id);
	
	List<Booking> findByBookingDate(LocalDateTime date);
	
	List<Booking> findByStatus(BookingStatus status);
	
	@Query("select b.passengers from Booking b where b.id=?1")
	List<Passenger> getAllPassengersInABooking(Integer id);
	
	@Query(" select b.payment from Booking b where b.id=?1")
	List<Payment> getPaymentDetailsOfBooking(Integer id);
}
