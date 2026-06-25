package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.*;
import com.airtribe.ridewise.strategy.*;
import java.util.*;

public class RideService {

private RideMatchingStrategy matchingStrategy;
private FareStrategy fareStrategy;

public RideService(RideMatchingStrategy m,FareStrategy f){
    matchingStrategy=m;
    fareStrategy=f;
}

public Ride requestRide(Rider rider,double distance,List<Driver> drivers){

Ride ride=new Ride(1,rider,distance);

Driver driver=matchingStrategy.findDriver(rider,drivers);

ride.assignDriver(driver);
driver.setAvailable(false);

return ride;
}

public void completeRide(Ride ride){

double fare=fareStrategy.calculateFare(ride);

ride.complete(fare);
}

}