package com.example.trip;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditTripActivity extends AppCompatActivity {

    private EditText fromEditText, toEditText, dayEditText, monthEditText, yearEditText, hourEditText, minuteEditText;
    private ImageView tripImageView;
    private Button saveButton;
    private CheckBox planeCheckBox, busCheckBox, carCheckBox;
    private Trip trip;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_trip);

        trip = (Trip) getIntent().getSerializableExtra("trip_data");

        tripImageView = findViewById(R.id.tripImageView);
        fromEditText = findViewById(R.id.fromEditText);
        toEditText = findViewById(R.id.toEditText);
        dayEditText = findViewById(R.id.dayEditText);
        monthEditText = findViewById(R.id.monthEditText);
        yearEditText = findViewById(R.id.yearEditText);
        hourEditText = findViewById(R.id.hourEditText);
        minuteEditText = findViewById(R.id.minuteEditText);
        saveButton = findViewById(R.id.saveButton);

        planeCheckBox = findViewById(R.id.planeCheckBox);
        busCheckBox = findViewById(R.id.busCheckBox);
        carCheckBox = findViewById(R.id.carCheckBox);

        // Set existing trip details to the UI elements
        tripImageView.setImageResource(trip.getImageResource());
        fromEditText.setText(trip.getFrom());
        toEditText.setText(trip.getTo());
        dayEditText.setText(String.valueOf(trip.getDay()));
        monthEditText.setText(String.valueOf(trip.getMonth()));
        yearEditText.setText(String.valueOf(trip.getYear()));
        hourEditText.setText(String.valueOf(trip.getHour()));
        minuteEditText.setText(String.valueOf(trip.getMinute()));

        // Set transportation checkboxes
        planeCheckBox.setChecked(trip.isPlane());
        busCheckBox.setChecked(trip.isBus());
        carCheckBox.setChecked(trip.isCar());

        // Save the trip data when Save button is clicked
        saveButton.setOnClickListener(v -> {
            // تحديث بيانات الرحلة
            trip.setFrom(fromEditText.getText().toString());
            trip.setTo(toEditText.getText().toString());
            trip.setDay(Integer.parseInt(dayEditText.getText().toString()));
            trip.setMonth(Integer.parseInt(monthEditText.getText().toString()));
            trip.setYear(Integer.parseInt(yearEditText.getText().toString()));
            trip.setHour(Integer.parseInt(hourEditText.getText().toString()));
            trip.setMinute(Integer.parseInt(minuteEditText.getText().toString()));

            // تحديد وسائل النقل
            trip.setPlane(planeCheckBox.isChecked());
            trip.setBus(busCheckBox.isChecked());
            trip.setCar(carCheckBox.isChecked());

            // إرسال البيانات المعدلة إلى `HomeActivity`
            Intent resultIntent = new Intent();
            resultIntent.putExtra("updated_trip", trip);  // إرسال الرحلة المعدلة
            resultIntent.putExtra("updated_position", getIntent().getIntExtra("position", -1));  // إرسال الموقع
            setResult(RESULT_OK, resultIntent);  // إرسال النتيجة
            finish();  // العودة إلى `HomeActivity`
        });



    }
}
