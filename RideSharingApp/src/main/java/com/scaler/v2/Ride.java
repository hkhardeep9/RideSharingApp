package com.scaler.v2;

import com.scaler.v2.Strategy.FareStrategy;

public class Ride {
    private Passenger passenger;
    private Driver driver;
    private double distance;

    private FareStrategy fareStrategy;
    private double fare;
    private RideStatus rideStatus;

    public Ride(Passenger passenger, Driver driver, double distance, FareStrategy fareStrategy) {
        this.passenger = passenger;
        this.driver = driver;
        this.distance = distance;
        this.fareStrategy = fareStrategy;
        this.rideStatus = RideStatus.SCHEDULED;
    }

    public void calculateFare(){
        this.fare = fareStrategy.calFare(driver.getVehicle(), distance);
    }

    public void updateStatus(RideStatus status){
        this.rideStatus = status;
        noitfyUsers(status);
    }
    public void noitfyUsers(RideStatus status){
        passenger.notify("your ride is " + status);
        driver.notify("Ride Satus is " + status);
    }

    public double getFare(){
        return fare;
    }
}
