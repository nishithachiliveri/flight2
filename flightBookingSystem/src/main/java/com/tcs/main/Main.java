package com.tcs.main;

import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.tcs.config.AppConfig;
import com.tcs.controller.FlightBookingController;
import com.tcs.model.Flight;
import com.tcs.service.FlightServiceImpl;

public class Main {
    public static void main(String[] args) {
        // Initialize Spring context using the AppConfig class
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Scanner sc = new Scanner(System.in);

        // Get the FlightBookingController bean from the Spring context
        FlightBookingController flightBookingController = context.getBean(FlightBookingController.class);
        FlightServiceImpl flightService = context.getBean(FlightServiceImpl.class);
        Flight flight1 = new Flight("F001", "AI101", "Bengaluru", "Delhi", "06:50 AM", "09:30 AM",1000.0, 200, 150, "ACTIVE", "2025-01-26");
        Flight flight2 = new Flight("F002", "AI102", "Hyderabad", "Mumbai", "03:40 PM", "05:35 PM", 2000.0, 180, 180, "ACTIVE", "2025-01-26");
        flightService.addFlight(flight1);
        flightService.addFlight(flight2);
        
        while(true) {
        	System.out.println("\n FLIGHT BOOKING SYSTEM");
        	System.out.println("--------------------------\n");
        	flightBookingController.showMenu();
        	System.out.println("Choose the option that you want");
        	String option = sc.next();
        	switch(option) {
        	case "1" : flightBookingController.viewFlights();break;
        	case "2" : flightBookingController.searchFlightsandBook();break;
        	case "3" : flightBookingController.viewBookings();break;
        	case "4" : flightBookingController.cancelBooking();break;
        	case "5" : System.exit(0);
        	default: System.out.println("Invalid option");
        	}
        }
    }
}
