package com.tcs.utility;

import com.tcs.model.Flight;

public interface FareCalculator {
    double calculateFare(Flight flight, int seatCount);
}