package com.ridesync.entity;

public class Rider {
    private int riderId;
    private String firstName;
    private String lastName;
    private String phone;
    public Rider() {}
    public Rider(int riderId, String firstName, String lastName, String phone) {
        this.riderId = riderId; setFirstName(firstName); setLastName(lastName); setPhone(phone);
    }
    public int getRiderId() { return riderId; }
    public void setRiderId(int riderId) { this.riderId = riderId; }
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
    public String getPhone() { return phone; }
    public void setPhone(String phone) {
        if (phone == null || phone.isBlank()) throw new IllegalArgumentException("Phone cannot be empty.");
        this.phone = phone;
    }
    @Override public String toString() { return "Rider{id=" + riderId + ", name='" + firstName + " " + lastName + "', phone='" + phone + "'}"; }
}