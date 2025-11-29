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

public class LoginActivity extends AppCompatActivity {

    private EditText edtEmail, edtPassword;
    private CheckBox chkRememberLogin;
    private Button btnLogin;
    private TextView txtGoToSignup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtEmail = findViewById(R.id.edtLoginEmail);
        edtPassword = findViewById(R.id.edtLoginPassword);
        chkRememberLogin = findViewById(R.id.chkRememberLogin);
        btnLogin = findViewById(R.id.btnLogin);
        txtGoToSignup = findViewById(R.id.txtGoToSignup);

        if (PrefsManager.isRememberMe(this)) {
            edtEmail.setText(PrefsManager.getUserEmail(this));
            edtPassword.setText(PrefsManager.getUserPassword(this));
            chkRememberLogin.setChecked(true);
        }

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String emailInput = edtEmail.getText().toString().trim();
                String passInput = edtPassword.getText().toString().trim();

                String savedEmail = PrefsManager.getUserEmail(LoginActivity.this);
                String savedPass = PrefsManager.getUserPassword(LoginActivity.this);

                if (emailInput.equals(savedEmail) && passInput.equals(savedPass)) {
                    PrefsManager.setLoggedIn(LoginActivity.this, true);
                    PrefsManager.setRememberMe(LoginActivity.this, chkRememberLogin.isChecked());

                    startActivity(new Intent(LoginActivity.this, MainActivity.class));
                    finish();
                } else {
                    Toast.makeText(LoginActivity.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                }
            }
        });

        txtGoToSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LoginActivity.this, SignupActivity.class));
                finish();
            }
        });
    }
}
