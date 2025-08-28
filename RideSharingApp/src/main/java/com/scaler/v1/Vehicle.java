package com.scaler.v1;

public class Vehicle {
    String nubmerPlate;
    String type;

    public Vehicle(String nubmerPlate, String type) {
        this.nubmerPlate = nubmerPlate;
        this.type = type;
    }

    public String getNubmerPlate() {
        return nubmerPlate;
    }

    public void setNubmerPlate(String nubmerPlate) {
        this.nubmerPlate = nubmerPlate;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
