package com.scaler.v2.Strategy;

import com.scaler.v2.Vehicle;

public class LuxuryFareStrategy implements FareStrategy{
    @Override
    public double calFare(Vehicle vehicle, double distance) {
        // additional 50% charge for luxury
        return vehicle.getFarePerKm()*distance*1.5;
    }
}
