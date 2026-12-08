package com.ridesync.entity;

public class SurgeFareStrategy extends FareStrategy {
    private double multiplier;
    public SurgeFareStrategy(double multiplier) {
        if (multiplier < 1.0) throw new IllegalArgumentException("Surge multiplier must be at least 1.0.");
        this.multiplier = multiplier;
    }
    public double getMultiplier() { return multiplier; }
    @Override public double calculateFare(double distanceKm) {
        if (distanceKm < 0) throw new IllegalArgumentException("Distance cannot be negative.");
        return (30.0 + distanceKm * 12.0) * multiplier;
    }
}
