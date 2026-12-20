package com.karan.hotelbooking.service;

import java.util.List;

import com.karan.hotelbooking.model.HotelBooking;

public interface HotelBookingService {
	
	// Create a Booking
	public abstract HotelBooking createBooking(HotelBooking hotelBooking);
	
	
	// Read All Bookings
	public abstract List<HotelBooking> getAllBookings();
	
	
	// Get Booking By ID
	public abstract HotelBooking getBookingById(Long bookingId);
	
	
	// Update Booking
	public abstract HotelBooking updateBooking(Long bookingId, HotelBooking hotelBooking);
	
	
	// Cancel Booking
	public abstract String cancelBooking(Long bookingId);
	
	
	// Check Booking Status
	public abstract String getBookingStatus(Long bookingId);

}
