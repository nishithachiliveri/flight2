package com.tcs.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.tcs.model.Booking;
import com.tcs.model.Flight;
import com.tcs.model.Passenger;
import com.tcs.service.BookingService;
import com.tcs.service.FlightService;

public class FlightBookingController {
    private FlightService flightService;
    private BookingService bookingService;

    // Constructor Injection
    public FlightBookingController(FlightService flightService, BookingService bookingService) {
        this.flightService = flightService;
        this.bookingService = bookingService;
    }
    
    public void viewBookings() {
    	List<Booking> bookings = bookingService.getAllBookings();
    	if(bookings.size() == 0) {
    		System.out.println("No bookings found");
    		return;
    	}
    	System.out.println("\nList of your bookings");
    	System.out.println("--------------------------\n");
        bookings.forEach(System.out::println);
    }
    
    public void cancelBooking() {
    	List<Booking> bookings = bookingService.getAllBookings();
    	if(bookings.size() == 0) {
    		System.out.println("No bookings found to cancel");
    		return;
    	}
    	System.out.println("\nList of your bookings");
    	System.out.println("--------------------------\n");
        bookings.forEach(System.out::println);
    	System.out.println("Enter booking id to cancel");
    	Scanner sc = new Scanner(System.in);
    	String cancelBookingId = sc.nextLine();
    	Booking cancelledBooking = bookingService.cancelBooking(cancelBookingId);
    	if(cancelledBooking != null) {
    		Flight cancelledBookingFLight = cancelledBooking.getFlight();
            flightService.updateFlight(cancelledBookingFLight, cancelledBookingFLight.getAvailableSeats()+cancelledBooking.getPassengers().size());
    	}

    }
    
    public void viewFlights() {
    	List<Flight> flights = flightService.getAllFlights();
    	if(flights.size() == 0) {
    		System.out.println("No flight found");
    		return;
    	}
    	System.out.println("\nList of your flights");
    	System.out.println("--------------------------\n");
    	flights.forEach(System.out::println);
    }

    public void showMenu() {
        // Console-based UI
        System.out.println("1. View Flights");
        System.out.println("2. Search Flights and book");
        System.out.println("3. View Booking");
        System.out.println("4. Cancel Booking");
        System.out.println("5. Exit");
    }

    public void searchFlights(String source, String destination, String travelDate) {
        List<Flight> availableFlights = flightService.searchFlights(source, destination, travelDate);
        availableFlights.forEach(System.out::println);
    }
    public void searchFlightsandBook() {
        Scanner scanner = new Scanner(System.in);
        
        viewFlights();

        // Example: Searching Flights
        System.out.println("Enter Source Airport Code:");
        String source = scanner.next();

        System.out.println("Enter Destination Airport Code:");
        String destination = scanner.next();

        System.out.println("Enter Travel Date (YYYY-MM-DD):");
        String travelDate = scanner.next();

        // Call FlightService to get available flights
        System.out.println("Searching for flights...");
        List<Flight> availableFlights = flightService.searchFlights(source, destination, travelDate);
        if (availableFlights.size() == 0) {
        	System.out.println("No flights found");
        	return;
        }
        availableFlights.forEach(System.out::println);


        // Example: Booking a flight
        System.out.println("Enter the flight ID you want to book:");
        String flightId = scanner.next();
        
        Flight selectedFlight = flightService.getFlightDetails(flightId);
        if (selectedFlight == null) {
        	System.out.println("Invalid flight ID: " + flightId);
        	return;
        }

        System.out.println("Enter Number of Seats:");
        int seatsRequested = Integer.parseInt(scanner.next());
        
        boolean seatsAvailable = flightService.checkAvailability(selectedFlight, seatsRequested);
        if (!seatsAvailable) {
        	System.out.println("Not enough available seats. Only " + selectedFlight.getAvailableSeats() + " seats available.");
        }
        
        List<Passenger> passengers = new ArrayList<>();

        // Get passenger details for the requested number of seats
        for (int i = 1; i <= seatsRequested; i++) {
            System.out.println("Enter details for Passenger " + i);

            // Collect passenger information
            System.out.println("Enter Name:");
            String name = scanner.next();

            System.out.println("Enter Age:");
            int age = Integer.parseInt(scanner.next());

            System.out.println("Enter Gender (M/F):");
            String gender = scanner.next();

            System.out.println("Enter Contact Number:");
            String contactNumber = scanner.next();

            System.out.println("Enter Email:");
            String email = scanner.next();

            // Create a new Passenger object and add it to the list
            Passenger passenger = new Passenger(name, age, gender, contactNumber, email);
            passengers.add(passenger);
        }
        
        
        Booking result = bookingService.saveBooking(selectedFlight, passengers, seatsRequested, "CONFIRMED");
        System.out.println(result);
        flightService.updateFlight(selectedFlight, selectedFlight.getAvailableSeats()-seatsRequested);
        
    }

    // Other methods for booking, viewing, and canceling bookings
}
