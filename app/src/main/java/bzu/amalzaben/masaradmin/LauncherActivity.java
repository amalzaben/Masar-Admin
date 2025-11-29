package bzu.amalzaben.masaradmin;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class LauncherActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (!PrefsManager.hasSeenOnboarding(this)) {
            // First time ever → onboarding
            startActivity(new Intent(this, OnboardingActivity.class));
        } else {
            // Always go to Login
            startActivity(new Intent(this, LoginActivity.class));
        }
        finish();
    }
}
