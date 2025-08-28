package com.scaler.v2;


public class Passenger extends User {
    public Passenger(String name, Location location, String email) {
        super(name, location, email);
    }

    public void notify(String msg){
        System.out.println("passenger "+msg);
    }
}
