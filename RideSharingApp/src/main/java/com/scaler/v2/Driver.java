package com.scaler.v2;



public class Driver extends User{

    private Vehicle vehicle;

    public Driver(String name, Location location, String email, Vehicle vehicle) {
        super(name, location, email);
        this.vehicle = vehicle;
    }

    @Override
    public void notify(String msg) {
        System.out.println("driver " + msg);
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
}
