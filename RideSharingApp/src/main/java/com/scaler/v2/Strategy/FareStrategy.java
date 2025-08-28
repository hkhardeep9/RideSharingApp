package com.scaler.v2.Strategy;

import com.scaler.v2.Vehicle;

public interface FareStrategy {
    double calFare(Vehicle vehicle, double distance);
}
