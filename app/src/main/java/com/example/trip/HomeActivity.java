package com.example.trip;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity implements TripAdapter.OnTripItemClickListener {

    private RecyclerView recyclerView;
    private TripAdapter tripAdapter;
    private List<Trip> tripList;
    private List<Trip> filteredList;
    private Button addButton;
    private EditText searchEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        searchEditText = findViewById(R.id.searchEditText);  // Search field for input
        addButton = findViewById(R.id.add_button);  // Add button

        // Load trips from SharedPreferences
        loadTripsFromSharedPreferences();

        // Set up the adapter with the trip list
        filteredList = new ArrayList<>(tripList);
        tripAdapter = new TripAdapter(filteredList, this);
        recyclerView.setAdapter(tripAdapter);

        // Add button click listener to open AddTripActivity
        addButton.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, AddTripActivity.class);
            startActivityForResult(intent, 1); // Use onActivityResult to get the added trip data
        });

        // Add TextWatcher to search field for real-time search without pressing the button
        searchEditText.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int start, int count, int after) {
                // Not needed here
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int start, int before, int count) {
                String searchQuery = charSequence.toString().toLowerCase();
                filterTrips(searchQuery);  // Filter trips based on search input
            }

            @Override
            public void afterTextChanged(android.text.Editable editable) {
                // Check if the search field is empty, if so return to the HomeActivity
                if (editable.toString().isEmpty()) {
                    loadTripsFromSharedPreferences(); // Reset to original trip list when cleared
                    tripAdapter.notifyDataSetChanged(); // Update the RecyclerView
                }
            }
        });
    }

    @Override
    public void onEditClick(int position) {
        Trip selectedTrip = tripList.get(position);
        Intent intent = new Intent(HomeActivity.this, EditTripActivity.class);
        intent.putExtra("trip_data", selectedTrip);  // Pass the selected trip data
        startActivityForResult(intent, 1);
    }

    @Override
    public void onDeleteClick(int position) {
        // Ensure the index is valid
        if (position >= 0 && position < tripList.size()) {
            // Remove the item from the list
            tripList.remove(position);

            // Notify the adapter about the removed item
            tripAdapter.notifyItemRemoved(position);
            tripAdapter.notifyItemRangeChanged(position, tripList.size());  // Update other items if necessary

            // Save the updated trip list to SharedPreferences
            saveTripsToSharedPreferences();
        } else {
            // Display an error message if the index is invalid
            Toast.makeText(HomeActivity.this, "Invalid trip index", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onTripClick(int position) {
        Trip selectedTrip = tripList.get(position);

        Intent intent = new Intent(HomeActivity.this, TripDetailsActivity.class);
        intent.putExtra("trip_data", selectedTrip);
        intent.putExtra("position", position);   // ضروري علشان نعرف أي عنصر يتعدل
        startActivityForResult(intent, 2);       // خليها startActivityForResult مش startActivity
    }






    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data != null) {

            Trip updatedTrip = (Trip) data.getSerializableExtra("updated_trip");
            int updatedPosition = data.getIntExtra("updated_position", -1);

            if (updatedTrip != null && updatedPosition != -1) {

                tripList.set(updatedPosition, updatedTrip);
                tripAdapter.notifyItemChanged(updatedPosition);


                saveTripsToSharedPreferences();

            }

            // إذا تمت إضافة رحلة جديدة
            Trip newTrip = (Trip) data.getSerializableExtra("new_trip");
            if (newTrip != null) {
                tripList.add(newTrip);  // إضافة الرحلة الجديدة
                tripAdapter.notifyItemInserted(tripList.size() - 1);  // إعلام المحول بالعنصر الجديد
                saveTripsToSharedPreferences();
            }

            // إذا تم حذف رحلة
            int deletedPosition = data.getIntExtra("deleted_trip_position", -1);
            if (deletedPosition != -1) {
                tripList.remove(deletedPosition);  // حذف الرحلة من القائمة
                tripAdapter.notifyItemRemoved(deletedPosition);  // إعلام المحول بحذف العنصر
                tripAdapter.notifyItemRangeChanged(deletedPosition, tripList.size());  // تحديث العناصر الأخرى
                saveTripsToSharedPreferences();
            }
        }
    }



    // Save trip list to SharedPreferences


    // Load trip list from SharedPreferences
    // لحفظ الرحلات في SharedPreferences
    // لحفظ الرحلات في SharedPreferences
    private void saveTripsToSharedPreferences() {
        SharedPreferences sharedPreferences = getSharedPreferences("TripsData", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        Gson gson = new Gson();
        String json = gson.toJson(tripList);  // تحويل قائمة الرحلات إلى JSON
        editor.putString("tripList", json);   // حفظ القائمة في SharedPreferences
        editor.apply();  // تطبيق التغييرات
    }

    // لاسترجاع الرحلات من SharedPreferences
    private void loadTripsFromSharedPreferences() {
        SharedPreferences sharedPreferences = getSharedPreferences("TripsData", MODE_PRIVATE);
        Gson gson = new Gson();
        String json = sharedPreferences.getString("tripList", null);

        if (json != null) {
            // إذا كانت البيانات موجودة في SharedPreferences، يتم تحميلها
            Type type = new TypeToken<List<Trip>>() {}.getType();
            tripList = gson.fromJson(json, type);
        } else {
            // إذا لم تكن هناك بيانات، يتم تهيئة القائمة كقائمة فارغة
            tripList = new ArrayList<>();
        }
    }

    // Method to filter trips based on search query
    private void filterTrips(String searchQuery) {
        List<Trip> resultList = new ArrayList<>();

        for (Trip trip : tripList) {
            // Filter by trip name (From/To)
            boolean matchesSearch = trip.getFrom().toLowerCase().contains(searchQuery) || trip.getTo().toLowerCase().contains(searchQuery);

            if (matchesSearch) {
                resultList.add(trip);
            }
        }

        filteredList.clear();
        filteredList.addAll(resultList);
        tripAdapter.notifyDataSetChanged();
    }
}
