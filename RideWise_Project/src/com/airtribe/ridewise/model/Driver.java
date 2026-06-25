package com.airtribe.ridewise.model;

public class Driver {

    private int id;
    private String name;
    private String location;
    private boolean available=true;

    public Driver(int id,String name,String location){
        this.id=id;
        this.name=name;
        this.location=location;
    }

    public boolean isAvailable(){ return available; }

    public void setAvailable(boolean value){
        available=value;
    }

    public String getName(){
        return name;
    }
}