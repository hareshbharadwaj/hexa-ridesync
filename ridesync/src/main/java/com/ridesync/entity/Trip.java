package com.ridesync.entity;
import java.time.LocalDateTime;

public class Trip {
    private int tripId;
    private int riderId;
    private Integer driverId;
    private LocalDateTime requestedAt;
    private LocalDateTime matchedAt;
    private String status = "Requested";
    private double fare;
    public Trip() { requestedAt = LocalDateTime.now(); }
    public Trip(int tripId, int riderId, Integer driverId, LocalDateTime requestedAt, LocalDateTime matchedAt, String status, double fare) {
        this.tripId = tripId; this.riderId = riderId; this.driverId = driverId;
        this.requestedAt = requestedAt != null ? requestedAt : LocalDateTime.now(); this.matchedAt = matchedAt;
        if (status != null) this.status = status; setFare(fare);
    }
    public int getTripId() { return tripId; }
    public void setTripId(int tripId) { this.tripId = tripId; }
    public int getRiderId() { return riderId; }
    public void setRiderId(int riderId) { this.riderId = riderId; }
    public Integer getDriverId() { return driverId; }
    public void setDriverId(Integer driverId) { this.driverId = driverId; }
    public LocalDateTime getRequestedAt() { return requestedAt; }
    public void setRequestedAt(LocalDateTime requestedAt) { this.requestedAt = requestedAt; }
    public LocalDateTime getMatchedAt() { return matchedAt; }
    public void setMatchedAt(LocalDateTime matchedAt) { this.matchedAt = matchedAt; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public double getFare() { return fare; }
    public void setFare(double fare) { if (fare < 0) throw new IllegalArgumentException("Fare cannot be negative."); this.fare = fare; }
    @Override public String toString() { return "Trip{id=" + tripId + ", riderId=" + riderId + ", driverId=" + driverId + ", status='" + status + "', fare=" + fare + "}"; }
}
