package com.example.techconnect;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class CreateMeetupActivity extends AppCompatActivity {

    EditText titleInput, descInput, dateInput, locationInput;
    Spinner categoryInput;
    Button createButton;

    String selectedDateTime = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_meetup);

        titleInput = findViewById(R.id.titleInput);
        descInput = findViewById(R.id.descInput);
        dateInput = findViewById(R.id.dateInput);
        locationInput = findViewById(R.id.locationInput);
        categoryInput = findViewById(R.id.categoryInput);
        createButton = findViewById(R.id.createButton);

        // Spinner categories
        String[] categories = {
                "Android Development",
                "AI / Machine Learning",
                "Web Development",
                "Hackathon",
                "Tech Product Launch"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                categories
        );

        categoryInput.setAdapter(adapter);

        // Disable typing in date field
        dateInput.setFocusable(false);

        // Date picker
        dateInput.setOnClickListener(v -> showDatePicker());

        // Create Meetup Button
        createButton.setOnClickListener(v -> {

            String title = titleInput.getText().toString().trim();
            String desc = descInput.getText().toString().trim();
            String location = locationInput.getText().toString().trim();
            String category = categoryInput.getSelectedItem().toString();

            if(title.isEmpty() || desc.isEmpty() || location.isEmpty() || selectedDateTime.isEmpty()){

                Toast.makeText(this,"Please fill all fields",Toast.LENGTH_SHORT).show();
                return;
            }

            DataManager.meetupList.add(
                    new Meetup(title, desc, selectedDateTime, category, location)
            );

            Toast.makeText(this,"Meetup Created!",Toast.LENGTH_SHORT).show();

            finish();
        });
    }

    private void showDatePicker(){

        Calendar calendar = Calendar.getInstance();

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year, month, day) -> showTimePicker(year, month, day),
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        datePickerDialog.show();
    }

    private void showTimePicker(int year, int month, int day){

        Calendar calendar = Calendar.getInstance();

        TimePickerDialog timePickerDialog = new TimePickerDialog(
                this,
                (view, hour, minute) -> {

                    selectedDateTime =
                            day + "/" + (month + 1) + "/" + year +
                                    " " + hour + ":" + minute;

                    dateInput.setText(selectedDateTime);

                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true
        );

        timePickerDialog.show();
    }
}