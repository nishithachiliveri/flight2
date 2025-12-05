package com.tcs.utility;

import com.tcs.model.Booking;

public class EmailNotificationService implements NotificationService {
    @Override
    public void sendBookingConfirmation(Booking booking) {
        // Send email notification (simulating with System.out)
        System.out.println("Booking Confirmation: " + booking.getBookingId());
    }

    @Override
    public void sendCancellationNotification(Booking booking) {
        // Send cancellation email (simulating with System.out)
        System.out.println("Booking Cancelled: " + booking.getBookingId());
    }
}