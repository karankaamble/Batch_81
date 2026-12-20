package com.karan.hotelbooking.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.karan.hotelbooking.model.HotelBooking;
import com.karan.hotelbooking.service.HotelBookingService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/booking")
public class HotelController {
	
	@Autowired
    HotelBookingService hotelBookingService;

    // Create a Booking
    @PostMapping
    public HotelBooking createBooking(@RequestBody HotelBooking hotelBooking) {
        return hotelBookingService.createBooking(hotelBooking);
    }

    // Get All Bookings
    @GetMapping
    public List<HotelBooking> getAllBookings() {
        return hotelBookingService.getAllBookings();
    }

    // Get Booking By ID
    @GetMapping("/{bookingId}")
    public HotelBooking getBookingById(@PathVariable Long bookingId) {
        return hotelBookingService.getBookingById(bookingId);
    }

    // Update Booking
    @PutMapping("/{bookingId}")
    public HotelBooking updateBooking(
            @PathVariable Long bookingId,
            @RequestBody HotelBooking hotelBooking) {
        return hotelBookingService.updateBooking(bookingId, hotelBooking);
    }

    // Cancel Booking
    @DeleteMapping("/{bookingId}")
    public String cancelBooking(@PathVariable Long bookingId) {
        return hotelBookingService.cancelBooking(bookingId);
    }

    // Get Booking Status
    @GetMapping("/{bookingId}/status")
    public String getBookingStatus(@PathVariable Long bookingId) {
        return hotelBookingService.getBookingStatus(bookingId);
    }


}
