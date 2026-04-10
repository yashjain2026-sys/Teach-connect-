package com.example.techconnect;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MeetupDetailsActivity extends AppCompatActivity {

    TextView title, desc, date, category;
    Button registerButton, locationButton;

    Meetup meetup;

    @Override
    protected void onCreate(Bundle savedInstanceState){

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meetup_details);

        title = findViewById(R.id.detailTitle);
        desc = findViewById(R.id.detailDesc);
        date = findViewById(R.id.detailDate);
        category = findViewById(R.id.detailCategory);
        registerButton = findViewById(R.id.registerButton);
        locationButton = findViewById(R.id.locationButton);

        int index = getIntent().getIntExtra("index",0);

        meetup = DataManager.meetupList.get(index);

        title.setText(meetup.getTitle());
        desc.setText(meetup.getDescription());
        date.setText("Date: " + meetup.getDate());
        category.setText("Category: " + meetup.getCategory());

        // Register button
        registerButton.setOnClickListener(v -> {

            if(!DataManager.registeredMeetups.contains(meetup)) {

                DataManager.registeredMeetups.add(meetup);

                Toast.makeText(this,
                        "Registered Successfully!",
                        Toast.LENGTH_SHORT).show();

            } else {

                Toast.makeText(this,
                        "Already Registered",
                        Toast.LENGTH_SHORT).show();
            }

        });

        // Open Google Maps
        locationButton.setOnClickListener(v -> {

            String location = meetup.getLocation();

            Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));

            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");

            startActivity(mapIntent);

        });

    }
}