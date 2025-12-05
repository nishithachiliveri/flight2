package com.tcs.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.tcs.model.Flight;

public class InMemoryFlightDAOImpl implements FlightDAO {
    private List<Flight> flights = new ArrayList<>();
    
    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    @Override
    public List<Flight> searchFlights(String source, String destination, String travelDate) {
        // Implement search logic
        return flights.stream()
                .filter(f -> f.getSource().equalsIgnoreCase(source) &&
                             f.getDestination().equalsIgnoreCase(destination) &&
                             f.getTravelDate().equalsIgnoreCase(travelDate))
                .collect(Collectors.toList());
    }

    @Override
    public Flight getFlightById(String flightId) {
    	for (Flight flight : flights) {
            if (flight.getFlightId().equals(flightId)) {
                return flight; // Return the flight if the ID matches
            }
        }
		return null;
    }
    
    public boolean checkAvailability(Flight selectedFlight, int seatsRequested) {
        if (selectedFlight != null) {
            // Check if the requested number of seats is less than or equal to available seats
            return selectedFlight.getAvailableSeats() >= seatsRequested;
        }
        return false; // Return false if the flight is null (not found)
    }
    
    @Override
    public List<Flight> getAllFlights() {
        return flights;
    }

    @Override
    public void updateFlight(Flight flight, int newAvailableSeats) {
    	flight.setAvailableSeats(newAvailableSeats);
        // Update flight details
    }
}
