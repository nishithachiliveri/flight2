package com.tcs.dao;

import java.util.List;

import com.tcs.model.Booking;
import com.tcs.model.Flight;
import com.tcs.model.Passenger;

public interface BookingDAO {
    Booking getBookingById(String bookingId);
    void updateBooking(Booking booking);
    public List<Booking> getAllBookings();
    public Booking cancelBooking(String bookingId);
    public Booking saveBooking(Flight flight, List<Passenger> passengers, int seatCount, String status);
    default String generateUniqueBookingId() {
		return null;
	}
}
