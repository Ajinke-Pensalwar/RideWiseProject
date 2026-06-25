package com.airtribe.ridewise.model;

public class Ride {

    private int id;
    private Rider rider;
    private Driver driver;
    private double distance;
    private RideStatus status;
    private FareReceipt receipt;

    public Ride(int id,Rider rider,double distance){
        this.id=id;
        this.rider=rider;
        this.distance=distance;
        status=RideStatus.REQUESTED;
    }

    public void assignDriver(Driver driver){
        this.driver=driver;
        status=RideStatus.ASSIGNED;
    }

    public void complete(double fare){
        status=RideStatus.COMPLETED;
        receipt=new FareReceipt(id,fare);
    }

    public Driver getDriver(){
        return driver;
    }

    public double getDistance(){
        return distance;
    }

    public FareReceipt getReceipt(){
        return receipt;
    }
}