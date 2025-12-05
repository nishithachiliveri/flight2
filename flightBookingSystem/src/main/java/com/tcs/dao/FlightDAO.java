package com.tcs.dao;

import java.util.List;

import com.tcs.model.Flight;

public interface FlightDAO {
	List<Flight> searchFlights(String source, String destination, String travelDate);
    Flight getFlightById(String flightId);
    public void updateFlight(Flight selectedFlight, int newAvailableSeats);
    public List<Flight> getAllFlights();
    public void addFlight(Flight f);
    public boolean checkAvailability(Flight selectedFlight, int seatsRequested);
}
