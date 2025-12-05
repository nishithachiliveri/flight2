package com.tcs.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.tcs.controller.FlightBookingController;
import com.tcs.dao.BookingDAO;
import com.tcs.dao.FlightDAO;
import com.tcs.dao.InMemoryBookingDAOImpl;
import com.tcs.dao.InMemoryFlightDAOImpl;
import com.tcs.service.BookingService;
import com.tcs.service.BookingServiceImpl;
import com.tcs.service.FlightService;
import com.tcs.service.FlightServiceImpl;
import com.tcs.utility.DefaultFareCalculator;
import com.tcs.utility.EmailNotificationService;
import com.tcs.utility.FareCalculator;
import com.tcs.utility.NotificationService;

//AppConfig.java
@Configuration
@ComponentScan(basePackages = "com.tcs")
public class AppConfig {
 
 @Bean
 public FlightDAO flightDAO() {
     return new InMemoryFlightDAOImpl();
 }

 @Bean
 public BookingDAO bookingDAO() {
	 InMemoryBookingDAOImpl bookingDao = new InMemoryBookingDAOImpl(fareCalculator(), notificationService());
     return bookingDao;
 }

 @Bean
 public FareCalculator fareCalculator() {
     return new DefaultFareCalculator();
 }

 @Bean
 public NotificationService notificationService() {
     return new EmailNotificationService();
 }

 @Bean
 public FlightService flightService() {
     return new FlightServiceImpl(flightDAO());
 }

 @Bean
 public BookingService bookingService() {
     BookingServiceImpl bookingService = new BookingServiceImpl(bookingDAO());
     return bookingService;
 }

 @Bean
 public FlightBookingController flightBookingController() {
     return new FlightBookingController(flightService(), bookingService());
//     return new FlightBookingController();

 }
}
