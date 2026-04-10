package com.example.techconnect;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class OrganizerDashboardActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState){

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_organizer_dashboard);

        Button create = findViewById(R.id.createMeetup);

        create.setOnClickListener(v -> {

            startActivity(new Intent(this,CreateMeetupActivity.class));

        });
    }
}