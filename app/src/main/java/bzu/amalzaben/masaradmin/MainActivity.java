package bzu.amalzaben.masaradmin;


import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

import bzu.amalzaben.masaradmin.entity.Trip;

public class MainActivity extends AppCompatActivity implements TripAdapter.OnTripClickListener {

    private RecyclerView recyclerView;
    private TripAdapter adapter;
    private ArrayList<Trip> allTrips = new ArrayList<>();
    private ArrayList<Trip> filteredTrips = new ArrayList<>();
    private FloatingActionButton fabAdd;
    private EditText edtSearch;
    private Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerTrips);
        fabAdd = findViewById(R.id.fabAddTrip);
        edtSearch = findViewById(R.id.edtSearch);
        btnLogout = findViewById(R.id.btnLogout);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Load trips from SharedPreferences
        allTrips = PrefsManager.getTrips(this);
        if (allTrips.isEmpty()) {
            // First run → load dummy data then save it
            allTrips = DummyData.getInitialTrips(this);
            PrefsManager.saveTrips(this, allTrips);
        }

        filteredTrips.clear();
        filteredTrips.addAll(allTrips);

        adapter = new TripAdapter(filteredTrips, this);
        recyclerView.setAdapter(adapter);

        // Add new trip
        fabAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MainActivity.this, AddTripActivity.class);
                startActivity(i);
            }
        });

        // Search filter
        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // not used
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // not used
            }

            @Override
            public void afterTextChanged(Editable s) {
                filterTrips(s.toString());
            }
        });

        // Logout
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PrefsManager.setLoggedIn(MainActivity.this, false);
                // Keep email/password so they appear again in login fields
                Intent i = new Intent(MainActivity.this, LoginActivity.class);
                i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(i);
                finish();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Reload trips from SharedPreferences (in case something was added/edited)
        allTrips = PrefsManager.getTrips(this);
        filterTrips(edtSearch.getText().toString());
    }

    private void filterTrips(String query) {
        filteredTrips.clear();
        if (query == null || query.trim().isEmpty()) {
            filteredTrips.addAll(allTrips);
        } else {
            String lower = query.toLowerCase();
            for (Trip t : allTrips) {
                if ((t.getDestination() != null && t.getDestination().toLowerCase().contains(lower))
                        || (t.getFromLocation() != null && t.getFromLocation().toLowerCase().contains(lower))) {
                    filteredTrips.add(t);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }

    // ===== TripAdapter.OnTripClickListener =====

    @Override
    public void onTripClick(int position) {
        // Get the trip from the filtered list
        Trip clicked = filteredTrips.get(position);

        // Pass its stable ID instead of list index
        Intent i = new Intent(this, EditTripActivity.class);
        i.putExtra("trip_id", clicked.getId());
        startActivity(i);
    }

    @Override
    public void onDeleteClick(int position) {
        final Trip toDelete = filteredTrips.get(position);
        showDeleteDialog(toDelete);
    }

    private void showDeleteDialog(final Trip toDelete) {
        new AlertDialog.Builder(this)
                .setTitle("Delete trip")
                .setMessage("Are you sure you want to delete this trip?")
                .setPositiveButton("Delete", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int which) {
                        // Remove from the main list
                        allTrips.remove(toDelete);
                        // Save back to SharedPreferences
                        PrefsManager.saveTrips(MainActivity.this, allTrips);
                        // Re-filter based on current search text
                        filterTrips(edtSearch.getText().toString());
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
