package com.scaler.v2;

abstract public class Vehicle {
    protected String numberPlate;

    public Vehicle(String numberPlate) {
        this.numberPlate = numberPlate;
    }

    //Fare Calculation
    public abstract double getFarePerKm();
}
