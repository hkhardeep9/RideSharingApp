package com.scaler.v2;

public class Location {
    double latitude;
    double longitude;

    public Location(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    //Usage
    //loc1.calcDistance(loc2)
    public double calculateDistance(Location two) {
        double dx = this.latitude - two.latitude;
        double dy = this.longitude - two.longitude;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
