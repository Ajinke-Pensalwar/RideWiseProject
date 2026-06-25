package com.airtribe.ridewise;

import com.airtribe.ridewise.model.*;
import com.airtribe.ridewise.service.*;
import com.airtribe.ridewise.strategy.*;

public class Main {
    public static void main(String[] args) {

        RiderService riderService = new RiderService();
        DriverService driverService = new DriverService();

        RideService rideService = new RideService(
                new NearestDriverStrategy(),
                new DefaultFareStrategy()
        );

        Rider rider = new Rider(1, "Ajay", "Pune");
        riderService.register(rider);

        Driver driver = new Driver(1, "Rahul", "Pune");
        driverService.registerDriver(driver);

        Ride ride = rideService.requestRide(
                rider,
                10,
                driverService.getAvailableDrivers()
        );

        rideService.completeRide(ride);

        System.out.println("Ride completed");
        System.out.println("Driver: " + ride.getDriver().getName());
        System.out.println("Fare: " + ride.getReceipt().getAmount());
    }
}