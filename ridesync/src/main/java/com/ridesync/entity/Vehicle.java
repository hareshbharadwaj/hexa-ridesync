package com.ridesync.entity;

public class Vehicle {
    private int vehicleId;
    private String plateNumber;
    private String model;
    public Vehicle() {}
    public Vehicle(int vehicleId, String plateNumber, String model) {
        this.vehicleId = vehicleId; setPlateNumber(plateNumber); setModel(model);
    }
    public int getVehicleId() { return vehicleId; }
    public void setVehicleId(int vehicleId) { this.vehicleId = vehicleId; }
    public String getPlateNumber() { return plateNumber; }
    public void setPlateNumber(String plateNumber) {
        if (plateNumber == null || plateNumber.isBlank()) throw new IllegalArgumentException("Plate number cannot be empty.");
        this.plateNumber = plateNumber;
    }
    public String getModel() { return model; }
    public void setModel(String model) {
        if (model == null || model.isBlank()) throw new IllegalArgumentException("Model cannot be empty.");
        this.model = model;
    }
    @Override public String toString() { return "Vehicle{id=" + vehicleId + ", plate='" + plateNumber + "', model='" + model + "'}"; }
}