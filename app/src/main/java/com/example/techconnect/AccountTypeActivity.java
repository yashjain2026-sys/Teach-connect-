package com.example.techconnect;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class AccountTypeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState){

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_account_type);

        Button attendee = findViewById(R.id.btnAttendee);
        Button organizer = findViewById(R.id.btnOrganizer);

        // Attendee login
        attendee.setOnClickListener(v -> {

            startActivity(new Intent(this, LoginActivity.class));

        });

        // Organizer login
        organizer.setOnClickListener(v -> {

            startActivity(new Intent(this, OrganizerLoginActivity.class));

        });
    }
}