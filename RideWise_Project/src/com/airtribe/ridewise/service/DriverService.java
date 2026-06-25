package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Driver;
import java.util.*;

public class DriverService {

private List<Driver> drivers=new ArrayList<>();

public void registerDriver(Driver d){
    drivers.add(d);
}

public List<Driver> getAvailableDrivers(){
    List<Driver> result=new ArrayList<>();

    for(Driver d:drivers){
        if(d.isAvailable())
            result.add(d);
    }
    return result;
}
}