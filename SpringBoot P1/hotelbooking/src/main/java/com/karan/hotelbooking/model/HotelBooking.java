package com.karan.hotelbooking.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
@Setter
@Getter
@Table(name = "hotel_rooms")
public class HotelBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

        Long bookingId;
        String customerName;
        String roomNumber;
        String checkInDate;
        String checkOutDate;
        int numberOfDays;
        double pricePerNight;
        double totalAmount;
        String bookingStatus;
        String paymentStatus;

 

}
