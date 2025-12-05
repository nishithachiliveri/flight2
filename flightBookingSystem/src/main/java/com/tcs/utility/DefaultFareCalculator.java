package com.tcs.utility;

import com.tcs.model.Flight;

public class DefaultFareCalculator implements FareCalculator {
    @Override
    public double calculateFare(Flight flight, int seatCount) {
        return flight.getBaseFare() * seatCount;
    }
}