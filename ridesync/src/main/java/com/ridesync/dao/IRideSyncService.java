package com.ridesync.dao;

import com.ridesync.entity.Driver;
import com.ridesync.entity.LocationPing;
import com.ridesync.entity.Rider;
import com.ridesync.entity.Trip;
import com.ridesync.entity.Vehicle;
import com.ridesync.exception.DriverNotFoundException;
import com.ridesync.exception.NoDriversAvailableException;
import java.sql.SQLException;
import java.util.List;

public interface IRideSyncService {
    int registerDriver(Driver driver) throws SQLException;
    void updateDriverStatus(int driverId, String status) throws DriverNotFoundException, SQLException;
    Trip requestRide(int riderId, double lat, double lng) throws SQLException;
    Driver matchDriver(int tripId) throws NoDriversAvailableException, SQLException;
    void confirmMatch(int tripId, int driverId) throws DriverNotFoundException, SQLException;
    void startTrip(int tripId) throws SQLException;
    void completeTrip(int tripId, double fare) throws SQLException;
    void cancelTrip(int tripId, String reason) throws SQLException;
    void saveLocationPingsBatch(List<LocationPing> pings) throws SQLException;
    List<Driver> getAllDrivers() throws SQLException;
    List<Rider> getAllRiders() throws SQLException;
    List<Vehicle> getAllVehicles() throws SQLException;
    List<Trip> getRecentTrips(int limit) throws SQLException;
}
