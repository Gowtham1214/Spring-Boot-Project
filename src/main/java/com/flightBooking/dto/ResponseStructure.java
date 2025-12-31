package com.flightBooking.dto;



import com.flightBooking.entity.Booking;

import lombok.Data;

@Data
public class ResponseStructure<T> {
	
	private Integer status;
	private String message;
	private T data;
	

}
