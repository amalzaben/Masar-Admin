package bzu.amalzaben.masaradmin;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SignupActivity extends AppCompatActivity {

    private EditText edtName, edtEmail, edtPassword;
    private CheckBox chkRemember;
    private Button btnSignup;
    private TextView txtGoToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);
        chkRemember = findViewById(R.id.chkRememberSignup);
        btnSignup = findViewById(R.id.btnSignup);
        txtGoToLogin = findViewById(R.id.txtGoToLogin);

        btnSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = edtName.getText().toString().trim();
                String email = edtEmail.getText().toString().trim();
                String password = edtPassword.getText().toString().trim();

                if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(SignupActivity.this, "Fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                PrefsManager.saveUser(SignupActivity.this, name, email, password);

                if (chkRemember.isChecked()) {
                    PrefsManager.setRememberMe(SignupActivity.this, true);
                    PrefsManager.setLoggedIn(SignupActivity.this, true);
                    startActivity(new Intent(SignupActivity.this, MainActivity.class));
                } else {
                    PrefsManager.setRememberMe(SignupActivity.this, false);
                    PrefsManager.setLoggedIn(SignupActivity.this, false);
                    startActivity(new Intent(SignupActivity.this, LoginActivity.class));
                }
                finish();
            }
        });

        txtGoToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(SignupActivity.this, LoginActivity.class));
                finish();
            }
        });
    }
}
