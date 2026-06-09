package com.example.teacher.siswa;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.teacher.R;
import com.example.teacher.auth.SessionManager;
import com.example.teacher.database.DatabaseHelper;
import com.example.teacher.models.Materi;
import com.example.teacher.utils.NotificationHelper;
import java.util.List;

public class SiswaDashboardActivity extends AppCompatActivity {
    private TextView tvWelcome;
    private Button btnLogout, btnLihatMateri;
    private RecyclerView rvMateriTerbaru;
    private MateriSiswaAdapter adapter;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_siswa_dashboard);

        dbHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        tvWelcome = findViewById(R.id.tvWelcome);
        btnLogout = findViewById(R.id.btnLogout);
        btnLihatMateri = findViewById(R.id.btnLihatMateri);
        rvMateriTerbaru = findViewById(R.id.rvMateriTerbaru);

        tvWelcome.setText("Selamat datang di kelas, " + sessionManager.getUserName() + "!");

        btnLogout.setOnClickListener(v -> logout());
        btnLihatMateri.setOnClickListener(v -> {
            startActivity(new Intent(this, LihatMateriActivity.class));
        });

        setupRecyclerView();
        loadMateriTerbaru();
        checkNewMateri();
    }

    private void setupRecyclerView() {
        rvMateriTerbaru.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MateriSiswaAdapter();
        rvMateriTerbaru.setAdapter(adapter);
    }

    private void loadMateriTerbaru() {
        List<Materi> semuaMateri = dbHelper.getAllMateri();
        // Ambil 3 materi terbaru
        List<Materi> materiTerbaru = semuaMateri.size() > 3 ?
                semuaMateri.subList(0, Math.min(3, semuaMateri.size())) : semuaMateri;
        adapter.setMateriList(materiTerbaru);
    }

    private void checkNewMateri() {
        int newCount = dbHelper.getNewMateriCount();
        if (newCount > 0) {
            NotificationHelper.showNewMateriNotification(this, newCount);
            // Tandai sebagai sudah dilihat
            dbHelper.markAllMateriAsSeen();
        }
    }

    private void logout() {
        sessionManager.logout();
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadMateriTerbaru();
    }
}