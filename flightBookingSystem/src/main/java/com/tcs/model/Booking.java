package com.tcs.model;

import java.time.LocalDate;
import java.util.List;

public class Booking {
	private String bookingId;
    private Flight flight;
    private List<Passenger> passengers;
    private LocalDate bookingDate;
    private String travelDate;
    private double totalAmount;
    private String status; // CONFIRMED / CANCELLED
    
    public Booking() {
    	
    }
    public Booking(String bookingId, Flight flight, List<Passenger> passengers, LocalDate bookingDate,
			String travelDate, double totalAmount, String status) {
		this.bookingId = bookingId;
		this.flight = flight;
		this.passengers = passengers;
		this.bookingDate = bookingDate;
		this.travelDate = travelDate;
		this.totalAmount = totalAmount;
		this.status = status;
	}
	public String getBookingId() {
		return bookingId;
	}
	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
	}
	public Flight getFlight() {
		return flight;
	}
	public void setFlight(Flight flight) {
		this.flight = flight;
	}
	public List<Passenger> getPassengers() {
		return passengers;
	}
	public void setPassengers(List<Passenger> passengers) {
		this.passengers = passengers;
	}
	public LocalDate getBookingDate() {
		return bookingDate;
	}
	public void setBookingDate(LocalDate bookingDate) {
		this.bookingDate = bookingDate;
	}
	public String getTravelDate() {
		return travelDate;
	}
	public void setTravelDate(String travelDate) {
		this.travelDate = travelDate;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String toString() {
        return String.format("bookingId: %s; flight: %s; passengers: %d; bookingDate: %s; travelDate: %s; totalAmount: %.2f; status: %s;",
                             bookingId,
                             flight.toString(),  // Assuming flight is always not null
                             passengers.size(),  // Assuming passengers list is never null
                             bookingDate.toString(),
                             travelDate,
                             totalAmount,
                             status);
    }

}
