package com.scaler.v2;


import com.scaler.v2.Strategy.StandardFareStrategy;

public class Client {
    public static void main(String[] args) {
        Location loc1 = new Location(12.97, 14.87);
        Location loc2 = new Location(13.97, 15.87);
        Location loc3 = new Location(14.97, 16.87);

        // Create vehicles
        Vehicle car = new Car("MH12-1234");
        Vehicle bike = new Bike("MH12-9876");

        //Create Drivers
        Driver driver1 = new Driver("Alice", loc1,"alice@gmail.com",car);
        Driver driver2 = new Driver("Bob", loc3, "bob@gmail.com",bike);

        //Create passengers
        Passenger passenger1 = new Passenger("John",loc2,"John@gmail.com");
        Passenger passenger2 = new Passenger("Rahul",loc3,"rahul@gmail.com");
        Passenger passenger3 = new Passenger("Jane",loc3,"jane@gamil.com");

        RideMatchingService rideMatchingService = new RideMatchingService();
        rideMatchingService.addDriver(driver1);
        rideMatchingService.addDriver(driver2);
        rideMatchingService.requestRide(passenger1,10,new StandardFareStrategy());
    }
}
