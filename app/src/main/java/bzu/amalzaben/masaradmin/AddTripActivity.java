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

public class AddTripActivity extends AppCompatActivity {

    private EditText edtDestination, edtFrom, edtPrice, edtDate,
            edtStartTime, edtEndTime, edtDescription;
    private Switch switchLunch;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_trip);

        edtDestination = findViewById(R.id.edtDestination);
        edtFrom = findViewById(R.id.edtFromLocation);
        edtPrice = findViewById(R.id.edtPrice);
        edtDate = findViewById(R.id.edtDate);
        edtStartTime = findViewById(R.id.edtStartTime);
        edtEndTime = findViewById(R.id.edtEndTime);
        edtDescription = findViewById(R.id.edtDescription);
        switchLunch = findViewById(R.id.switchLunch);
        btnSave = findViewById(R.id.btnSaveTrip);

        // Load draft (only will have data if there was an interruption before)
        PrefsManager.DraftHolder draft = new PrefsManager.DraftHolder();
        PrefsManager.loadAddDraft(this, draft);
        edtDestination.setText(draft.dest);
        edtFrom.setText(draft.from);
        edtPrice.setText(draft.price);
        edtDate.setText(draft.date);
        edtStartTime.setText(draft.startTime);
        edtEndTime.setText(draft.endTime);
        edtDescription.setText(draft.desc);
        switchLunch.setChecked(draft.lunch);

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

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveTrip();
            }
        });
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (!isFinishing()) {
            PrefsManager.saveAddDraft(
                    this,
                    edtDestination.getText().toString(),
                    edtFrom.getText().toString(),
                    edtPrice.getText().toString(),
                    edtDate.getText().toString(),
                    edtStartTime.getText().toString(),
                    edtEndTime.getText().toString(),
                    switchLunch.isChecked(),
                    edtDescription.getText().toString()
            );
        }
    }

    private void showDatePicker() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dpd = new DatePickerDialog(this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker datePicker, int y, int m, int d) {
                        edtDate.setText(y + "-" + (m + 1) + "-" + d);
                    }
                }, year, month, day);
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

    private void saveTrip() {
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

        ArrayList<Trip> trips = PrefsManager.getTrips(this);
        int id = PrefsManager.getNextTripId(this);

        int imageRes = R.drawable.ic_tree_logo;

        Trip newTrip = new Trip(id, dest, from, price, date, start, end, lunch, desc, imageRes);
        trips.add(newTrip);
        PrefsManager.saveTrips(this, trips);


        PrefsManager.clearAddDraft(this);

        Toast.makeText(this, "Trip added", Toast.LENGTH_SHORT).show();
        finish();
    }
}
