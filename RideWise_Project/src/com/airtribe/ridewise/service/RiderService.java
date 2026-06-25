package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Rider;
import java.util.*;

public class RiderService {

private List<Rider> riders=new ArrayList<>();

public void register(Rider r){
    riders.add(r);
}
}