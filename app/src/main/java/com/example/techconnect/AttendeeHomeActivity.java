package com.example.techconnect;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

public class AttendeeHomeActivity extends AppCompatActivity {

    ListView discoverList, upcomingList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendee_home);

        discoverList = findViewById(R.id.discoverList);
        upcomingList = findViewById(R.id.upcomingList);

        DataManager.loadDefaultEvents();

        discoverList.setAdapter(
                new MeetupAdapter(this, DataManager.meetupList)
        );

        upcomingList.setAdapter(
                new MeetupAdapter(this, DataManager.registeredMeetups)
        );

        discoverList.setOnItemClickListener((parent, view, position, id) -> {

            Intent intent = new Intent(this, MeetupDetailsActivity.class);
            intent.putExtra("index", position);
            startActivity(intent);

        });
    }

    @Override
    protected void onResume() {

        super.onResume();

        discoverList.setAdapter(
                new MeetupAdapter(this, DataManager.meetupList)
        );

        upcomingList.setAdapter(
                new MeetupAdapter(this, DataManager.registeredMeetups)
        );
    }
}