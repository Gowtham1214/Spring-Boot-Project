package com.flightBooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flightBooking.entity.Passenger;

public interface PassengerRepository extends JpaRepository<Passenger, Integer> {

	List<Passenger> findByContactNumber(Long contactNumber);
}
