// DummyData.java
package bzu.amalzaben.masaradmin;

import android.content.Context;

import java.util.ArrayList;

import bzu.amalzaben.masaradmin.entity.Trip;

public class DummyData {

    public static ArrayList<Trip> getInitialTrips(Context context) {
        ArrayList<Trip> trips = new ArrayList<>();

        trips.add(new Trip(
                PrefsManager.getNextTripId(context),
                "Birzeit",
                "Ramallah",
                50.0,
                "2025-03-10",
                "08:00",
                "17:00",
                true,
                "Trip Example",
                R.drawable.ic_tree_logo
        ));


        return trips;
    }
}
