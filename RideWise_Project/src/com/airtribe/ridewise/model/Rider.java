package com.airtribe.ridewise.model;

public class Rider {
    private int id;
    private String name;
    private String location;

    public Rider(int id, String name, String location){
        this.id=id;
        this.name=name;
        this.location=location;
    }

    public String getLocation(){ return location; }
}