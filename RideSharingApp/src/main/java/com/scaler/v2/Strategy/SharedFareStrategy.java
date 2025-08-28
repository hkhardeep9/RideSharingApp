package com.scaler.v2.Strategy;

import com.scaler.v2.Vehicle;

public class SharedFareStrategy implements FareStrategy {
    @Override
    public double calFare(Vehicle vehicle, double distance) {
        //50% discount for sharedFaredStrategy
        return vehicle.getFarePerKm()*distance*0.5;
    }
}
