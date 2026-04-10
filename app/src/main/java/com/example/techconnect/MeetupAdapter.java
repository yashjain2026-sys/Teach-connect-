package com.example.techconnect;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import java.util.ArrayList;

public class MeetupAdapter extends ArrayAdapter<Meetup> {

    Context context;
    ArrayList<Meetup> meetups;

    public MeetupAdapter(Context context, ArrayList<Meetup> meetups) {
        super(context, 0, meetups);
        this.context = context;
        this.meetups = meetups;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {

            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.event_card, parent, false);
        }

        Meetup meetup = meetups.get(position);

        TextView title = convertView.findViewById(R.id.titleText);
        TextView date = convertView.findViewById(R.id.dateText);
        TextView location = convertView.findViewById(R.id.locationText);
        Button view = convertView.findViewById(R.id.viewButton);

        title.setText(meetup.getTitle());
        date.setText("Date: " + meetup.getDate());
        location.setText("Venue: " + meetup.getLocation());

        view.setOnClickListener(v -> {

            Intent intent = new Intent(context, MeetupDetailsActivity.class);
            intent.putExtra("index", position);
            context.startActivity(intent);

        });

        return convertView;
    }
}