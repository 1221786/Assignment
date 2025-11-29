package com.example.trip;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class TripDetailsActivity extends AppCompatActivity {

    private TextView fromValue, toValue, dateValue, timeValue, transportValue, tripTypeValue;
    private ImageView tripImageView;
    private Button editButton, deleteButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_details);

        fromValue = findViewById(R.id.fromValue);
        toValue = findViewById(R.id.toValue);
        dateValue = findViewById(R.id.dateValue);
        timeValue = findViewById(R.id.timeValue);
        transportValue = findViewById(R.id.transportValue);
        tripTypeValue = findViewById(R.id.tripTypeValue);
        tripImageView = findViewById(R.id.tripImageView);
        editButton = findViewById(R.id.editButton);
        deleteButton = findViewById(R.id.deleteButton);

        // Get trip data from the Intent
        Trip trip = (Trip) getIntent().getSerializableExtra("trip_data");

        if (trip != null) {
            fromValue.setText(trip.getFrom());
            toValue.setText(trip.getTo());
            dateValue.setText(trip.getDate());
            timeValue.setText(trip.getTime());
            transportValue.setText(trip.getTransport());
            tripTypeValue.setText(trip.getTripType());
            tripImageView.setImageResource(trip.getImageResource());
        }

        // Set listeners for Edit and Delete buttons
        // Inside the edit button listener in TripDetailsActivity
        // Inside TripDetailsActivity

        editButton.setOnClickListener(v -> {
            Intent intent = new Intent(TripDetailsActivity.this, EditTripActivity.class);
            intent.putExtra("trip_data", trip);  // إرسال بيانات الرحلة المعدلة
            intent.putExtra("position", getIntent().getIntExtra("position", -1));  // إرسال الفهرس للموقع
            startActivityForResult(intent, 1);  // افتح النشاط وتوقع النتيجة
        });


        deleteButton.setOnClickListener(v -> {
            // Send the position of the deleted trip back to HomeActivity
            Intent resultIntent = new Intent();
            resultIntent.putExtra("deleted_trip_position", getIntent().getIntExtra("position", -1)); // Pass position for deletion
            setResult(RESULT_OK, resultIntent);
            finish(); // Close this activity after deletion
        });



    }

    // Handling the result from EditTripActivity

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data != null) {
            // Get updated trip data
            Trip updatedTrip = (Trip) data.getSerializableExtra("updated_trip");
            int position = data.getIntExtra("updated_position", -1);

            // Send updated trip data back to HomeActivity
            Intent resultIntent = new Intent();
            resultIntent.putExtra("updated_trip", updatedTrip);
            resultIntent.putExtra("updated_position", position);  // Send the position of the updated trip
            setResult(RESULT_OK, resultIntent);

            // Close this activity and return to HomeActivity
            finish();
        }
    }

}
