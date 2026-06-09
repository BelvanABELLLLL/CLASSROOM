package com.example.teacher.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.teacher.R;
import com.example.teacher.database.DatabaseHelper;
import com.example.teacher.guru.GuruDashboardActivity;
import com.example.teacher.models.User;
import com.example.teacher.siswa.SiswaDashboardActivity;

public class LoginActivity extends AppCompatActivity {
    private EditText etEmail, etPassword;
    private RadioGroup rgRole;
    private Button btnLogin, btnRegister;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dbHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        rgRole = findViewById(R.id.rgRole);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);

        btnLogin.setOnClickListener(v -> loginUser());
        btnRegister.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
        });
    }

    private void loginUser() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Email dan password harus diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        User user = dbHelper.authenticateUser(email, password);
        if (user != null) {
            sessionManager.createLoginSession(user.getId(), user.getEmail(), user.getName(), user.getRole());

            if (user.getRole().equals("guru")) {
                startActivity(new Intent(this, GuruDashboardActivity.class));
            } else {
                startActivity(new Intent(this, SiswaDashboardActivity.class));
            }
            finish();
        } else {
            Toast.makeText(this, "Email atau password salah", Toast.LENGTH_SHORT).show();
        }
    }
}