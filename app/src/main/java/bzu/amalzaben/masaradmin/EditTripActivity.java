package bzu.amalzaben.masaradmin;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Calendar;

import bzu.amalzaben.masaradmin.entity.Trip;

public class EditTripActivity extends AppCompatActivity {

    private EditText edtDestination, edtFrom, edtPrice, edtDate,
            edtStartTime, edtEndTime, edtDescription;
    private Switch switchLunch;
    private Button btnUpdate;
    private int tripIndex = -1;
    private ArrayList<Trip> trips;
    private Trip currentTrip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_trip);

        edtDestination = findViewById(R.id.edtDestinationEdit);
        edtFrom = findViewById(R.id.edtFromLocationEdit);
        edtPrice = findViewById(R.id.edtPriceEdit);
        edtDate = findViewById(R.id.edtDateEdit);
        edtStartTime = findViewById(R.id.edtStartTimeEdit);
        edtEndTime = findViewById(R.id.edtEndTimeEdit);
        edtDescription = findViewById(R.id.edtDescriptionEdit);
        switchLunch = findViewById(R.id.switchLunchEdit);
        btnUpdate = findViewById(R.id.btnUpdateTrip);

        // Load all trips from SharedPreferences
        trips = PrefsManager.getTrips(this);

        // Read the trip ID that was passed from MainActivity
        int tripId = getIntent().getIntExtra("trip_id", -1);

        if (tripId == -1) {
            Toast.makeText(this, "Trip not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Find the trip with this ID
        for (int i = 0; i < trips.size(); i++) {
            if (trips.get(i).getId() == tripId) {
                tripIndex = i;
                currentTrip = trips.get(i);
                break;
            }
        }

        if (currentTrip == null) {
            Toast.makeText(this, "Trip not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Load the trip data into the fields
        edtDestination.setText(currentTrip.getDestination());
        edtFrom.setText(currentTrip.getFromLocation());
        edtPrice.setText(String.valueOf(currentTrip.getPrice()));
        edtDate.setText(currentTrip.getDate());
        edtStartTime.setText(currentTrip.getStartTime());
        edtEndTime.setText(currentTrip.getEndTime());
        edtDescription.setText(currentTrip.getDescription());
        switchLunch.setChecked(currentTrip.isIncludesLunch());

        // Pickers
        edtDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showDatePicker();
            }
        });

        edtStartTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showTimePicker(edtStartTime);
            }
        });

        edtEndTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showTimePicker(edtEndTime);
            }
        });

        // Update button
        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                updateTrip();
            }
        });
    }


    private void showDatePicker() {
        final Calendar c = Calendar.getInstance();
        int y = c.get(Calendar.YEAR);
        int m = c.get(Calendar.MONTH);
        int d = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dpd = new DatePickerDialog(this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker datePicker, int year, int month, int dayOfMonth) {
                        edtDate.setText(year + "-" + (month + 1) + "-" + dayOfMonth);
                    }
                }, y, m, d);
        dpd.show();
    }

    private void showTimePicker(final EditText target) {
        final Calendar c = Calendar.getInstance();
        int hour = c.get(Calendar.HOUR_OF_DAY);
        int minute = c.get(Calendar.MINUTE);

        TimePickerDialog tpd = new TimePickerDialog(this,
                new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker timePicker, int h, int m) {
                        String time = String.format("%02d:%02d", h, m);
                        target.setText(time);
                    }
                }, hour, minute, true);
        tpd.show();
    }

    private void updateTrip() {
        String dest = edtDestination.getText().toString().trim();
        String from = edtFrom.getText().toString().trim();
        String priceStr = edtPrice.getText().toString().trim();
        String date = edtDate.getText().toString().trim();
        String start = edtStartTime.getText().toString().trim();
        String end = edtEndTime.getText().toString().trim();
        String desc = edtDescription.getText().toString().trim();
        boolean lunch = switchLunch.isChecked();

        if (dest.isEmpty() || from.isEmpty() || priceStr.isEmpty() || date.isEmpty()) {
            Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceStr);
        } catch (Exception e) {
            Toast.makeText(this, "Invalid price", Toast.LENGTH_SHORT).show();
            return;
        }

        // Update the currentTrip object
        currentTrip.setDestination(dest);
        currentTrip.setFromLocation(from);
        currentTrip.setPrice(price);
        currentTrip.setDate(date);
        currentTrip.setStartTime(start);
        currentTrip.setEndTime(end);
        currentTrip.setIncludesLunch(lunch);
        currentTrip.setDescription(desc);

        // Save the whole list back to SharedPreferences
        PrefsManager.saveTrips(this, trips);
        // Clear any old edit draft
        PrefsManager.clearEditDraft(this);

        Toast.makeText(this, "Trip updated", Toast.LENGTH_SHORT).show();
        finish();
    }
}
