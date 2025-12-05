package com.tcs.service;

import java.util.List;

import com.tcs.dao.FlightDAO;
import com.tcs.model.Flight;

public class FlightServiceImpl implements FlightService {
    private FlightDAO flightDAO;
//    private InMemoryFlightDAOImpl flightDAO;
//
    // Constructor Injection
    public FlightServiceImpl(FlightDAO flightDAO) {
        this.flightDAO = flightDAO;
    }
    
    @Override
    public void addFlight(Flight f) {
    	flightDAO.addFlight(f);
    }
    
    @Override
    public List<Flight> getAllFlights(){
    	return flightDAO.getAllFlights();
    }

    @Override
    public List<Flight> searchFlights(String source, String destination, String travelDate) {
        return flightDAO.searchFlights(source, destination, travelDate);
    }

    @Override
    public Flight getFlightDetails(String flightId) {
        return flightDAO.getFlightById(flightId);
    }
    
    @Override
    public boolean checkAvailability(Flight selectedFlight, int seatsRequested) {
    	return flightDAO.checkAvailability(selectedFlight, seatsRequested);
    }

	@Override
	public void updateFlight(Flight selectedFlight, int newAvailableSeats) {
		flightDAO.updateFlight(selectedFlight, newAvailableSeats);
	}

}