package com.tcs.service;

import java.util.List;

import com.tcs.model.Flight;

public interface FlightService {
    List<Flight> searchFlights(String source, String destination, String travelDate);
    Flight getFlightDetails(String flightId);
    public List<Flight> getAllFlights();
    public void addFlight(Flight f);
    public boolean checkAvailability(Flight selectedFlight, int seatsRequested);
    public void updateFlight(Flight selectedFlight, int newAvailableSeats);
}