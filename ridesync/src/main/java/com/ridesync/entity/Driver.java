package com.ridesync.entity;

public class Driver {
    private int driverId;
    private String firstName;
    private String lastName;
    private int vehicleId;
    private String status = "Offline";
    private String zone;

    public Driver() {}
    public Driver(int driverId, String firstName, String lastName, int vehicleId, String status) {
        this.driverId = driverId; setFirstName(firstName); setLastName(lastName);
        this.vehicleId = vehicleId; setStatus(status);
    }
    public int getDriverId() { return driverId; }
    public void setDriverId(int driverId) { this.driverId = driverId; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.isBlank()) throw new IllegalArgumentException("First name cannot be empty.");
        this.firstName = firstName;
    }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) {
        if (lastName == null || lastName.isBlank()) throw new IllegalArgumentException("Last name cannot be empty.");
        this.lastName = lastName;
    }
    public int getVehicleId() { return vehicleId; }
    public void setVehicleId(int vehicleId) { this.vehicleId = vehicleId; }
    public String getStatus() { return status; }
    public void setStatus(String status) {
        if (status == null) throw new IllegalArgumentException("Status must be Online, Offline, or OnTrip.");
        String clean = status.trim();
        if (clean.equalsIgnoreCase("Online")) this.status = "Online";
        else if (clean.equalsIgnoreCase("Offline")) this.status = "Offline";
        else if (clean.equalsIgnoreCase("OnTrip") || clean.equalsIgnoreCase("On Trip")) this.status = "OnTrip";
        else throw new IllegalArgumentException("Status must be Online, Offline, or OnTrip.");
    }
    public String getZone() { return zone; }
    public void setZone(String zone) { this.zone = zone; }
    @Override public String toString() {
        return "Driver{id=" + driverId + ", name='" + firstName + " " + lastName + "', vehicleId=" + vehicleId + ", status='" + status + "'}";
    }
}