package com.scaler.v2.Strategy;

import com.scaler.v2.Vehicle;

public class StandardFareStrategy implements FareStrategy {
    @Override
    public double calFare(Vehicle vehicle, double distance) {
        return vehicle.getFarePerKm()*distance;
    }
}
