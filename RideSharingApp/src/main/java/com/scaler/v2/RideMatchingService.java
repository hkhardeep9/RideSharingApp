package com.scaler.v2;

import com.scaler.v2.Strategy.FareStrategy;

import java.util.ArrayList;
import java.util.List;

public class RideMatchingService {
    private List<Driver> availableDrivers = new ArrayList<>();

    public void addDriver(Driver driver){
        availableDrivers.add(driver);
    }

    public void requestRide(Passenger passenger, double distance, FareStrategy fareStrategy){

        if(availableDrivers.isEmpty()){
            passenger.notify(String.format("No drivers are available"));
        }
        //find the nearest driver available
        Driver nearestDriver =  findNearestDriver(passenger.getLocation());
        //Mediator
        availableDrivers.remove(nearestDriver);

        Ride ride = new Ride(passenger,nearestDriver,distance,fareStrategy);
        ride.calculateFare();

        //Change status of the Ride
        passenger.notify("Ride scheduled with fare Rs " + ride.getFare());
        nearestDriver.notify("You have a new ride request " + ride.getFare());

        ride.updateStatus(RideStatus.PROGRESS);

        ride.updateStatus(RideStatus.COMPLETED);
        //Driver is availbale now
        availableDrivers.add(nearestDriver);
    }

    private Driver findNearestDriver(Location passengerLocation){
        Driver assignedDriver = null;
        double minDistance = Double.MAX_VALUE;

        for(Driver driver : availableDrivers){
            double distance = driver.getLocation().calculateDistance(passengerLocation);
            if(distance < minDistance){
                assignedDriver = driver;
                minDistance = distance;
            }
        }
        return assignedDriver;
    }

}
