package com.example.techconnect;

public class Meetup {

    String title;
    String description;
    String date;
    String category;
    String location;

    public Meetup(String title,String description,String date,String category,String location){

        this.title = title;
        this.description = description;
        this.date = date;
        this.category = category;
        this.location = location;
    }

    public String getTitle(){ return title; }
    public String getDescription(){ return description; }
    public String getDate(){ return date; }
    public String getCategory(){ return category; }
    public String getLocation(){ return location; }
}