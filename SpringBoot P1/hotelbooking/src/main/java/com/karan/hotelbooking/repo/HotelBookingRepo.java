package com.karan.hotelbooking.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.karan.hotelbooking.model.HotelBooking;

@Repository
public interface HotelBookingRepo extends JpaRepository<HotelBooking, Long> {

}