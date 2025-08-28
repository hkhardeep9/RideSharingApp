package com.scaler.v1;

import java.util.Locale;

public class Client {
    public static void main(String[] args) {
        Location loc1 = new Location(12.97, 14.87);
        Location loc2 = new Location(13.97, 15.87);
        Location loc3 = new Location(14.97, 16.87);

        // Create vehicles
        Vehicle car = new Vehicle("MH12-1234","Car");
        Vehicle bike = new Vehicle("MH12-9876","Bike");

        //Create Drivers
        Driver driver1 = new Driver("Alice", loc2, car);
        Driver driver2 = new Driver("Bob", loc3, bike);

        //Create passengers
        Passenger passenger1 = new Passenger("John",loc2);
        Passenger passenger2 = new Passenger("Rahul",loc3);
        Passenger passenger3 = new Passenger("Jane",loc3);

        //Ride sharing app
        RideSharingAppService app = new RideSharingAppService();
        app.addPassenger(passenger1);
        app.addPassenger(passenger2);
        app.addPassenger(passenger3);
        app.addDriver(driver1);
        app.addDriver(driver2);

        //Book the ride
        app.bookRide(passenger1,10);
        app.bookRide(passenger2,20);
        app.bookRide(passenger2,30);


    }
}
