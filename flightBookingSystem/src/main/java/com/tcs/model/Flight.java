package com.tcs.model;

public class Flight {
	private String flightId;
    private String airlineName;
    private String source;
    private String destination;
    private String departureTime;
    private String arrivalTime;
    private double baseFare;
    private int totalSeats;
    private int availableSeats;
    private String status;
    private String travelDate;
    
    public Flight() {
    	
    }
    public Flight(String flightId, String airlineName, String source, String destination, String departureTime,
			String arrivalTime, double baseFare, int totalSeats, int availableSeats, String status, String travelDate) {
		this.flightId = flightId;
		this.airlineName = airlineName;
		this.source = source;
		this.destination = destination;
		this.departureTime = departureTime;
		this.arrivalTime = arrivalTime;
		this.baseFare = baseFare;
		this.totalSeats = totalSeats;
		this.availableSeats = availableSeats;
		this.status = status;
		this.travelDate = travelDate;
	}
    
	public String getTravelDate() {
		return travelDate;
	}
	public void setTravelDate(String travelDate) {
		this.travelDate = travelDate;
	}
	public String getFlightId() {
		return flightId;
	}
	public void setFlightId(String flightId) {
		this.flightId = flightId;
	}
	public String getAirlineName() {
		return airlineName;
	}
	public void setAirlineName(String airlineName) {
		this.airlineName = airlineName;
	}
	public String getSource() {
		return source;
	}
	public void setSource(String source) {
		this.source = source;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public String getDepartureTime() {
		return departureTime;
	}
	public void setDepartureTime(String departureTime) {
		this.departureTime = departureTime;
	}
	public String getArrivalTime() {
		return arrivalTime;
	}
	public void setArrivalTime(String arrivalTime) {
		this.arrivalTime = arrivalTime;
	}
	public double getBaseFare() {
		return baseFare;
	}
	public void setBaseFare(double baseFare) {
		this.baseFare = baseFare;
	}
	public int getTotalSeats() {
		return totalSeats;
	}
	public void setTotalSeats(int totalSeats) {
		this.totalSeats = totalSeats;
	}
	public int getAvailableSeats() {
		return availableSeats;
	}
	public void setAvailableSeats(int availableSeats) {
		this.availableSeats = availableSeats;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	public String toString() {
        return String.format("Flight ID: %s ; Airline: %s ; Source: %s ; Destination: %s ; Departure: %s ; Arrival: %s ; Base Fare: %.2f ; Total Seats: %d ; Available Seats: %d ; Status: %s ; travelDate: %s",
                flightId, airlineName, source, destination, departureTime, arrivalTime, baseFare, totalSeats, availableSeats, status, travelDate);
    }
	
}