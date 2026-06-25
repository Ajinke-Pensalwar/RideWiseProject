package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.*;
import java.util.List;

public interface RideMatchingStrategy {
    Driver findDriver(Rider rider,List<Driver> drivers);
}