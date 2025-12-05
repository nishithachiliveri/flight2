package com.tcs.utility;

import com.tcs.model.Booking;

public interface NotificationService {
    void sendBookingConfirmation(Booking booking);
    void sendCancellationNotification(Booking booking);
}
