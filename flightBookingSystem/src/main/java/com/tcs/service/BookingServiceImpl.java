package com.tcs.service;

import java.util.List;

import com.tcs.dao.BookingDAO;
import com.tcs.model.Booking;
import com.tcs.model.Flight;
import com.tcs.model.Passenger;

// BookingServiceImpl.java
public class BookingServiceImpl implements BookingService {
    private BookingDAO bookingDAO;

    // Constructor Injection
    public BookingServiceImpl(BookingDAO bookingDAO) {
        this.bookingDAO = bookingDAO;
    }
    
    public Booking saveBooking(Flight flight, List<Passenger> passengers, int seatCount, String status) {
    	return bookingDAO.saveBooking(flight, passengers, seatCount, status);
    };
    
    public List<Booking> getAllBookings(){
    	return bookingDAO.getAllBookings();
    }


    
    public String generateUniqueBookingId() {
    	return bookingDAO.generateUniqueBookingId();
    }

    @Override
    public Booking getBooking(String bookingId) {
        return bookingDAO.getBookingById(bookingId);
    }

    @Override
    public Booking cancelBooking(String bookingId) {
        return bookingDAO.cancelBooking(bookingId);
    }
}
