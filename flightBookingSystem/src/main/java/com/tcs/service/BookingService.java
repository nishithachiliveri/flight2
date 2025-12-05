package com.tcs.service;

import java.util.List;

import com.tcs.model.Booking;
import com.tcs.model.Flight;
import com.tcs.model.Passenger;

public interface BookingService {
    default String generateUniqueBookingId() {
		return null;
	}
    Booking getBooking(String bookingId);
    public Booking saveBooking(Flight flight, List<Passenger> passengers, int seatCount, String status);
    public List<Booking> getAllBookings();
    public Booking cancelBooking(String bookingId);
}