package com.scaler.v1;

import java.util.ArrayList;
import java.util.List;

public class RideSharingAppService {

    //Matching service
    private List<Driver> drivers;

    private List<Passenger> passengers;

    public RideSharingAppService() {
        this.drivers = new ArrayList<>();
        this.passengers = new ArrayList<>();
    }

    //Methods to add drivers and passengers to the system
    public void addDriver(Driver driver) {
        drivers.add(driver);
    }

    public void addPassenger(Passenger passenger) {
        passengers.add(passenger);
    }

    //Booking rid
    public void bookRide(Passenger passenger,double distance) {
        //corner case
        if(drivers.isEmpty()){
            System.out.println("No drivers available for " + passenger.getName());
        }
        //Hard coded assignment logic
        //O(N)
        Driver assignedDriver = null;
        double minDistance = Double.MAX_VALUE;
        for (Driver driver : drivers) {
            double currentDriverDistance = calcDistance(passenger.getLocation(),driver.getLocation());
            if(currentDriverDistance < minDistance){
                minDistance = currentDriverDistance;
                assignedDriver = driver;
            }
        }

        //Fare calculation
        double expectedFare = calcFare(assignedDriver.getVehicle(),distance);

        //Track the driver state - BOOKED/AVAILABLE


        //Show driver and fare to the passenger
        System.out.println("Ride book for " + passenger.getName() + " with driver " + assignedDriver.getName() + " with fare " + expectedFare);
        System.out.println("Driver is on the way");
    }

    private double calcFare(Vehicle vehicle, double distance) {
       if(vehicle.getType().equals("Car")){
           return distance*20.0;
       }
       else if(vehicle.getType().equals("Bike")){
           return distance*15.0;
       }
       else{
           return distance*8.0; //hard coded value
       }
    }

    private double calcDistance(Location location1, Location location2) {
        double dx = location1.latitude - location2.latitude;
        double dy = location1.longitude - location2.longitude;
        return Math.sqrt(dx * dx + dy * dy);
    }



}
