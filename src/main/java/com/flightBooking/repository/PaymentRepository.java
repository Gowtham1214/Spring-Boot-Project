package com.flightBooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flightBooking.entity.Payment;
import com.flightBooking.entity.PaymentMode;
import com.flightBooking.entity.PaymentStatus;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {

	
	List<Payment> getPaymentByStatus(PaymentStatus status);
	
	List<Payment> findByAmountGreaterThan(Double amount);
	
	List<Payment> findByMode(PaymentMode mode);
}
