package com.tcs.dao;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.tcs.model.Booking;
import com.tcs.model.Flight;
import com.tcs.model.Passenger;
import com.tcs.utility.FareCalculator;
import com.tcs.utility.NotificationService;

public class InMemoryBookingDAOImpl implements BookingDAO {
    private List<Booking> bookings = new ArrayList<>();
    private static int nextBookingId = 1;
    private FareCalculator fareCalculator;
    private NotificationService notificationService;
    
    public InMemoryBookingDAOImpl(FareCalculator fareCalculator, NotificationService notificationService) {
    	this.fareCalculator = fareCalculator;
    	this.notificationService = notificationService;
    }
    
    @Override
    public Booking saveBooking(Flight flight, List<Passenger> passengers,int seatCount, String status) {

		// Create a new booking ID using the unique ID generator
		String bookingId = generateUniqueBookingId();
		
		// Set the booking date to the current date
		LocalDate bookingDate = LocalDate.now();
		
		double totalAmount = fareCalculator.calculateFare(flight, seatCount);
		
		// Create the Booking object
		Booking booking = new Booking(bookingId, flight, passengers, bookingDate, flight.getDepartureTime(), totalAmount, status);
		
		// Add the booking to the bookings list
		bookings.add(booking);
		
		notificationService.sendBookingConfirmation(booking);
		
		
		
		// Return the newly created booking
		return booking;
}
    
    public String generateUniqueBookingId() {
        return "BOOK-" + nextBookingId++;  // Increment the counter and return the ID
    }

    @Override
    public Booking getBookingById(String bookingId) {
    	for(Booking b:bookings){
    		if(b.getBookingId().equals(bookingId)) {
    			return b;
    		}
    	}
		return null;
        // Fetch booking by ID
    }
    public List<Booking> getAllBookings(){
    	return bookings;
    }


    @Override
    public void updateBooking(Booking booking) {
        // Update booking details
    }
    
    @Override
    public Booking cancelBooking(String bookingId) {
    	Booking booking = getBookingById(bookingId);
    	if(booking == null) {
    		System.out.println("Booking Id not found");
    		return null;
    	}
    	booking.setStatus("CANCELLED");
		notificationService.sendCancellationNotification(booking);;
    	return booking;
    }
}
