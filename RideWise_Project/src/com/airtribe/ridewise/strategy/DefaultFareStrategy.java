package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Ride;

public class DefaultFareStrategy implements FareStrategy {

public double calculateFare(Ride ride){
    return ride.getDistance()*10;
}
}