package bzu.amalzaben.masaradmin;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import bzu.amalzaben.masaradmin.entity.Trip;

public class PrefsManager {

    private static final String PREF_NAME = "masar_admin_prefs";

    // Onboarding & auth
    private static final String KEY_ONBOARDING_SEEN = "hasSeenOnboarding";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_REMEMBER_ME = "rememberMe";

    // User
    private static final String KEY_USER_NAME = "userName";
    private static final String KEY_USER_EMAIL = "userEmail";
    private static final String KEY_USER_PASSWORD = "userPassword";

    // Trips
    private static final String KEY_TRIPS_JSON = "tripsJson";
    private static final String KEY_NEXT_TRIP_ID = "nextTripId";

    // Draft add
    private static final String KEY_DRAFT_ADD_DEST = "draft_add_dest";
    private static final String KEY_DRAFT_ADD_FROM = "draft_add_from";
    private static final String KEY_DRAFT_ADD_PRICE = "draft_add_price";
    private static final String KEY_DRAFT_ADD_DATE = "draft_add_date";
    private static final String KEY_DRAFT_ADD_START = "draft_add_start";
    private static final String KEY_DRAFT_ADD_END = "draft_add_end";
    private static final String KEY_DRAFT_ADD_LUNCH = "draft_add_lunch";
    private static final String KEY_DRAFT_ADD_DESC = "draft_add_desc";

    // Draft edit (one at a time is enough)
    private static final String KEY_DRAFT_EDIT_DEST = "draft_edit_dest";
    private static final String KEY_DRAFT_EDIT_FROM = "draft_edit_from";
    private static final String KEY_DRAFT_EDIT_PRICE = "draft_edit_price";
    private static final String KEY_DRAFT_EDIT_DATE = "draft_edit_date";
    private static final String KEY_DRAFT_EDIT_START = "draft_edit_start";
    private static final String KEY_DRAFT_EDIT_END = "draft_edit_end";
    private static final String KEY_DRAFT_EDIT_LUNCH = "draft_edit_lunch";
    private static final String KEY_DRAFT_EDIT_DESC = "draft_edit_desc";

    private static SharedPreferences getPrefs(Context context) {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    // Onboarding
    public static boolean hasSeenOnboarding(Context context) {
        return getPrefs(context).getBoolean(KEY_ONBOARDING_SEEN, false);
    }

    public static void setHasSeenOnboarding(Context context, boolean value) {
        getPrefs(context).edit().putBoolean(KEY_ONBOARDING_SEEN, value).apply();
    }

    // Auth
    public static boolean isLoggedIn(Context context) {
        return getPrefs(context).getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public static void setLoggedIn(Context context, boolean value) {
        getPrefs(context).edit().putBoolean(KEY_IS_LOGGED_IN, value).apply();
    }

    public static boolean isRememberMe(Context context) {
        return getPrefs(context).getBoolean(KEY_REMEMBER_ME, false);
    }

    public static void setRememberMe(Context context, boolean value) {
        getPrefs(context).edit().putBoolean(KEY_REMEMBER_ME, value).apply();
    }

    public static void saveUser(Context context, String name, String email, String password) {
        getPrefs(context).edit()
                .putString(KEY_USER_NAME, name)
                .putString(KEY_USER_EMAIL, email)
                .putString(KEY_USER_PASSWORD, password)
                .apply();
    }

    public static String getUserEmail(Context context) {
        return getPrefs(context).getString(KEY_USER_EMAIL, "");
    }

    public static String getUserPassword(Context context) {
        return getPrefs(context).getString(KEY_USER_PASSWORD, "");
    }

    // Trips
    public static ArrayList<Trip> getTrips(Context context) {
        String json = getPrefs(context).getString(KEY_TRIPS_JSON, "");
        if (json.isEmpty()) {
            return new ArrayList<>();
        }
        Gson gson = new Gson();
        Type type = new TypeToken<ArrayList<Trip>>(){}.getType();
        return gson.fromJson(json, type);
    }

    public static void saveTrips(Context context, ArrayList<Trip> trips) {
        Gson gson = new Gson();
        String json = gson.toJson(trips);
        getPrefs(context).edit().putString(KEY_TRIPS_JSON, json).apply();
    }

    public static int getNextTripId(Context context) {
        int id = getPrefs(context).getInt(KEY_NEXT_TRIP_ID, 1);
        getPrefs(context).edit().putInt(KEY_NEXT_TRIP_ID, id + 1).apply();
        return id;
    }

    // Draft holder
    public static class DraftHolder {
        public String dest, from, price, date, startTime, endTime, desc;
        public boolean lunch;
    }

    // Add draft
    public static void saveAddDraft(Context context,
                                    String dest, String from,
                                    String price, String date,
                                    String start, String end,
                                    boolean lunch, String desc) {
        getPrefs(context).edit()
                .putString(KEY_DRAFT_ADD_DEST, dest)
                .putString(KEY_DRAFT_ADD_FROM, from)
                .putString(KEY_DRAFT_ADD_PRICE, price)
                .putString(KEY_DRAFT_ADD_DATE, date)
                .putString(KEY_DRAFT_ADD_START, start)
                .putString(KEY_DRAFT_ADD_END, end)
                .putBoolean(KEY_DRAFT_ADD_LUNCH, lunch)
                .putString(KEY_DRAFT_ADD_DESC, desc)
                .apply();
    }

    public static void loadAddDraft(Context context, DraftHolder holder) {
        SharedPreferences prefs = getPrefs(context);
        holder.dest = prefs.getString(KEY_DRAFT_ADD_DEST, "");
        holder.from = prefs.getString(KEY_DRAFT_ADD_FROM, "");
        holder.price = prefs.getString(KEY_DRAFT_ADD_PRICE, "");
        holder.date = prefs.getString(KEY_DRAFT_ADD_DATE, "");
        holder.startTime = prefs.getString(KEY_DRAFT_ADD_START, "");
        holder.endTime = prefs.getString(KEY_DRAFT_ADD_END, "");
        holder.lunch = prefs.getBoolean(KEY_DRAFT_ADD_LUNCH, false);
        holder.desc = prefs.getString(KEY_DRAFT_ADD_DESC, "");
    }

    public static void clearAddDraft(Context context) {
        getPrefs(context).edit()
                .remove(KEY_DRAFT_ADD_DEST)
                .remove(KEY_DRAFT_ADD_FROM)
                .remove(KEY_DRAFT_ADD_PRICE)
                .remove(KEY_DRAFT_ADD_DATE)
                .remove(KEY_DRAFT_ADD_START)
                .remove(KEY_DRAFT_ADD_END)
                .remove(KEY_DRAFT_ADD_LUNCH)
                .remove(KEY_DRAFT_ADD_DESC)
                .apply();
    }

    // Edit draft
    public static void saveEditDraft(Context context,
                                     String dest, String from,
                                     String price, String date,
                                     String start, String end,
                                     boolean lunch, String desc) {
        getPrefs(context).edit()
                .putString(KEY_DRAFT_EDIT_DEST, dest)
                .putString(KEY_DRAFT_EDIT_FROM, from)
                .putString(KEY_DRAFT_EDIT_PRICE, price)
                .putString(KEY_DRAFT_EDIT_DATE, date)
                .putString(KEY_DRAFT_EDIT_START, start)
                .putString(KEY_DRAFT_EDIT_END, end)
                .putBoolean(KEY_DRAFT_EDIT_LUNCH, lunch)
                .putString(KEY_DRAFT_EDIT_DESC, desc)
                .apply();
    }

    public static void loadEditDraft(Context context, DraftHolder holder) {
        SharedPreferences prefs = getPrefs(context);
        holder.dest = prefs.getString(KEY_DRAFT_EDIT_DEST, "");
        holder.from = prefs.getString(KEY_DRAFT_EDIT_FROM, "");
        holder.price = prefs.getString(KEY_DRAFT_EDIT_PRICE, "");
        holder.date = prefs.getString(KEY_DRAFT_EDIT_DATE, "");
        holder.startTime = prefs.getString(KEY_DRAFT_EDIT_START, "");
        holder.endTime = prefs.getString(KEY_DRAFT_EDIT_END, "");
        holder.lunch = prefs.getBoolean(KEY_DRAFT_EDIT_LUNCH, false);
        holder.desc = prefs.getString(KEY_DRAFT_EDIT_DESC, "");
    }

    public static void clearEditDraft(Context context) {
        getPrefs(context).edit()
                .remove(KEY_DRAFT_EDIT_DEST)
                .remove(KEY_DRAFT_EDIT_FROM)
                .remove(KEY_DRAFT_EDIT_PRICE)
                .remove(KEY_DRAFT_EDIT_DATE)
                .remove(KEY_DRAFT_EDIT_START)
                .remove(KEY_DRAFT_EDIT_END)
                .remove(KEY_DRAFT_EDIT_LUNCH)
                .remove(KEY_DRAFT_EDIT_DESC)
                .apply();
    }
}
