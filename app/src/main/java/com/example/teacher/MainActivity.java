package com.example.teacher;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import com.example.teacher.auth.LoginActivity;
import com.example.teacher.auth.SessionManager;
import com.example.teacher.guru.GuruDashboardActivity;
import com.example.teacher.siswa.SiswaDashboardActivity;

public class MainActivity extends AppCompatActivity {
    private static final int SPLASH_TIME = 2000;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sessionManager = new SessionManager(this);

        new Handler().postDelayed(() -> {
            if (sessionManager.isLoggedIn()) {
                String role = sessionManager.getUserRole();
                if (role.equals("guru")) {
                    startActivity(new Intent(MainActivity.this, GuruDashboardActivity.class));
                } else {
                    startActivity(new Intent(MainActivity.this, SiswaDashboardActivity.class));
                }
            } else {
                startActivity(new Intent(MainActivity.this, LoginActivity.class));
            }
            finish();
        }, SPLASH_TIME);
    }
}