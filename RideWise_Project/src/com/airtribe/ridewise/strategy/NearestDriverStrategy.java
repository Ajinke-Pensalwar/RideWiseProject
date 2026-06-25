package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.*;
import java.util.List;

public class NearestDriverStrategy implements RideMatchingStrategy {

public Driver findDriver(Rider rider,List<Driver> drivers){
    for(Driver d:drivers){
        if(d.isAvailable())
            return d;
    }
    return null;
}
}