package com.example.techconnect;

import java.util.ArrayList;

public class DataManager {

    public static ArrayList<Meetup> meetupList = new ArrayList<>();
    public static ArrayList<Meetup> registeredMeetups = new ArrayList<>();

    public static void loadDefaultEvents(){

        if(meetupList.size() > 0) return;

        meetupList.add(new Meetup(
                "Android Development Workshop",
                "Learn Android with hands-on coding",
                "20 April 2026 10:00 AM",
                "Workshop",
                "NMIMS Mumbai"
        ));

        meetupList.add(new Meetup(
                "AI & Machine Learning Meetup",
                "Discuss AI trends",
                "22 April 2026 5:00 PM",
                "AI",
                "Powai Tech Hub"
        ));

        meetupList.add(new Meetup(
                "Smartphone Launch Event",
                "Experience new flagship phone",
                "28 April 2026 4:00 PM",
                "Product Launch",
                "Jio Convention Center"
        ));

        meetupList.add(new Meetup(
                "Hackathon 2026",
                "24 hour coding challenge",
                "1 May 2026 9:00 AM",
                "Hackathon",
                "IIT Bombay"
        ));
    }
}