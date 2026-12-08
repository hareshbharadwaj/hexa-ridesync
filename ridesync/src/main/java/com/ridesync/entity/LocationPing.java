package com.ridesync.entity;
import java.time.LocalDateTime;

public class LocationPing {
    private long pingId;
    private int driverId;
    private double latitude;
    private double longitude;
    private LocalDateTime recordedAt;
    public LocationPing() { recordedAt = LocalDateTime.now(); }
    public LocationPing(long pingId, int driverId, double latitude, double longitude, LocalDateTime recordedAt) {
        this.pingId = pingId; this.driverId = driverId; setLatitude(latitude); setLongitude(longitude);
        this.recordedAt = recordedAt != null ? recordedAt : LocalDateTime.now();
    }
    public long getPingId() { return pingId; }
    public void setPingId(long pingId) { this.pingId = pingId; }
    public int getDriverId() { return driverId; }
    public void setDriverId(int driverId) { this.driverId = driverId; }
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { if (latitude < -90 || latitude > 90) throw new IllegalArgumentException("Latitude must be between -90 and 90."); this.latitude = latitude; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { if (longitude < -180 || longitude > 180) throw new IllegalArgumentException("Longitude must be between -180 and 180."); this.longitude = longitude; }
    public LocalDateTime getRecordedAt() { return recordedAt; }
    public void setRecordedAt(LocalDateTime recordedAt) { this.recordedAt = recordedAt; }
    @Override public String toString() { return "LocationPing{driverId=" + driverId + ", lat=" + latitude + ", lng=" + longitude + "}"; }
}
