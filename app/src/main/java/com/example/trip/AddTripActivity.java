package com.example.trip;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TimePicker;
import android.widget.DatePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class AddTripActivity extends AppCompatActivity {

    private Spinner fromSpinner, toSpinner, tripTypeSpinner;
    private Button selectDateButton, selectTimeButton, saveButton;
    private CheckBox planeCheckBox, busCheckBox, carCheckBox;
    private int selectedYear, selectedMonth, selectedDay, selectedHour, selectedMinute;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_trip);

        fromSpinner = findViewById(R.id.fromSpinner);
        toSpinner = findViewById(R.id.toSpinner);
        tripTypeSpinner = findViewById(R.id.tripTypeSpinner);

        selectDateButton = findViewById(R.id.selectDateButton);
        selectTimeButton = findViewById(R.id.selectTimeButton);
        saveButton = findViewById(R.id.saveButton);

        planeCheckBox = findViewById(R.id.planeCheckBox);
        busCheckBox = findViewById(R.id.busCheckBox);
        carCheckBox = findViewById(R.id.carCheckBox);

        // Load country names into spinners (Example countries)
        String[] countries = {"USA", "Canada", "Germany", "France", "Italy","London","paris"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, countries);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        fromSpinner.setAdapter(adapter);
        toSpinner.setAdapter(adapter);

        // Load trip types into tripTypeSpinner
        String[] tripTypes = {"Tourism", "Business"};
        ArrayAdapter<String> tripTypeAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, tripTypes);
        tripTypeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        tripTypeSpinner.setAdapter(tripTypeAdapter);

        // Date picker for selecting date
        selectDateButton.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            selectedYear = calendar.get(Calendar.YEAR);
            selectedMonth = calendar.get(Calendar.MONTH);
            selectedDay = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
                selectedYear = year;
                selectedMonth = month;
                selectedDay = dayOfMonth;
                Toast.makeText(AddTripActivity.this, "Date: " + selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear, Toast.LENGTH_SHORT).show();
            }, selectedYear, selectedMonth, selectedDay);
            datePickerDialog.show();
        });

        // Time picker for selecting time
        selectTimeButton.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            selectedHour = calendar.get(Calendar.HOUR_OF_DAY);
            selectedMinute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(this, (view, hourOfDay, minute) -> {
                selectedHour = hourOfDay;
                selectedMinute = minute;
                Toast.makeText(AddTripActivity.this, "Time: " + selectedHour + ":" + selectedMinute, Toast.LENGTH_SHORT).show();
            }, selectedHour, selectedMinute, true);
            timePickerDialog.show();
        });

        // Save the trip when the save button is clicked
        saveButton.setOnClickListener(v -> {
            String from = fromSpinner.getSelectedItem().toString();
            String to = toSpinner.getSelectedItem().toString();
            String tripType = tripTypeSpinner.getSelectedItem().toString();

            // Create a new Trip object
            Trip newTrip = new Trip(from, to, selectedDay, selectedMonth + 1, selectedYear, selectedHour, selectedMinute,
                    R.drawable.jerusalem_image, planeCheckBox.isChecked(), busCheckBox.isChecked(), carCheckBox.isChecked(),
                    "Transport", tripType);

            // Return the new trip back to HomeActivity
            Intent resultIntent = new Intent();
            resultIntent.putExtra("new_trip", newTrip);
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
}
