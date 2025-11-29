package bzu.amalzaben.masaradmin;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class OnboardingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        ImageView logo = findViewById(R.id.imgLogo);
        TextView title = findViewById(R.id.txtTitle);
        TextView subtitle = findViewById(R.id.txtSubtitle);
        Button btnGetStarted = findViewById(R.id.btnGetStarted);

        title.setText("Welcome to Masar Admin");
        subtitle.setText("Plan and manage your local nature trips.");

        btnGetStarted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PrefsManager.setHasSeenOnboarding(OnboardingActivity.this, true);
                startActivity(new Intent(OnboardingActivity.this, SignupActivity.class));
                finish();
            }
        });
    }
}
