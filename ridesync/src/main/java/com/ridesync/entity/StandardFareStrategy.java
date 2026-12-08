package com.ridesync.entity;

public class StandardFareStrategy extends FareStrategy {
    private static final double BASE_FARE = 30.0;
    private static final double PER_KM_RATE = 12.0;
    @Override public double calculateFare(double distanceKm) {
        if (distanceKm < 0) throw new IllegalArgumentException("Distance cannot be negative.");
        return BASE_FARE + distanceKm * PER_KM_RATE;
    }
}
