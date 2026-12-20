package com.karan.hotelbooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import com.karan.hotelbooking.model.HotelBooking;
import com.karan.hotelbooking.repo.HotelBookingRepo;

@Service
public class HotelBookingImpl implements HotelBookingService  {
	
	@Autowired
	HotelBookingRepo hotelBookingRepo;

	@Override
	public HotelBooking createBooking(HotelBooking hotelBooking) {
		hotelBooking.setPricePerNight(1000);
		long days = ChronoUnit.DAYS.between(
			    LocalDate.parse(hotelBooking.getCheckInDate()),
			    LocalDate.parse(hotelBooking.getCheckOutDate())
			);

			hotelBooking.setNumberOfDays((int) days);
			hotelBooking.setTotalAmount(
				    days * hotelBooking.getPricePerNight()
				);
			hotelBooking.setBookingStatus("CONFIRMED");
			hotelBooking.setPaymentStatus("PENDING");
		return hotelBookingRepo.save(hotelBooking);
	
	}
	
	// Get All Bookings
    @Override
    public List<HotelBooking> getAllBookings() {
        return hotelBookingRepo.findAll();
    }

    // Get Booking By ID
    @Override
    public HotelBooking getBookingById(Long bookingId) {
        return hotelBookingRepo.findById(bookingId).orElse(null);
    }

    // Update Booking
    @Override
    public HotelBooking updateBooking(Long bookingId, HotelBooking hotelBooking) {
        hotelBooking.setBookingId(bookingId);
        return hotelBookingRepo.save(hotelBooking);
    }

    // Cancel Booking
    @Override
    public String cancelBooking(Long bookingId) {
        hotelBookingRepo.deleteById(bookingId);
        return "Booking Cancelled Successfully";
    }

    // Get Booking Status
    @Override
    public String getBookingStatus(Long bookingId) {
        return hotelBookingRepo.findById(bookingId)
                .map(HotelBooking::getBookingStatus)
                .orElse("Booking Not Found");
    }

}
