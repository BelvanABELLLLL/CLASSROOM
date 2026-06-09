package com.example.teacher.guru;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.teacher.R;
import com.example.teacher.auth.SessionManager;
import com.example.teacher.database.DatabaseHelper;
import com.example.teacher.models.Materi;
import java.util.List;

public class GuruDashboardActivity extends AppCompatActivity {
    private TextView tvWelcome;
    private Button btnLogout, btnTambahMateri;
    private RecyclerView rvMateri;
    private MateriAdapter adapter;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guru_dashboard);

        dbHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        tvWelcome = findViewById(R.id.tvWelcome);
        btnLogout = findViewById(R.id.btnLogout);
        btnTambahMateri = findViewById(R.id.btnTambahMateri);
        rvMateri = findViewById(R.id.rvMateri);

        tvWelcome.setText("SIAP UNTUK MENGAJAR, " + sessionManager.getUserName() + "?");

        btnLogout.setOnClickListener(v -> logout());
        btnTambahMateri.setOnClickListener(v -> {
            startActivity(new Intent(this, TambahMateriActivity.class));
        });

        setupRecyclerView();
        loadMateri();
    }

    private void setupRecyclerView() {
        rvMateri.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MateriAdapter(materi -> showMateriOptions(materi));
        rvMateri.setAdapter(adapter);
    }

    private void loadMateri() {
        List<Materi> materiList = dbHelper.getAllMateri();
        adapter.setMateriList(materiList);
    }

    private void showMateriOptions(Materi materi) {
        String[] options = {"Edit", "Hapus", "Lihat"};
        new AlertDialog.Builder(this)
                .setTitle("Pilih Aksi")
                .setItems(options, (dialog, which) -> {
                    switch (which) {
                        case 0: // Edit
                            Intent intent = new Intent(this, EditMateriActivity.class);
                            intent.putExtra("MATERI_ID", materi.getId());
                            startActivity(intent);
                            break;
                        case 1: // Hapus
                            deleteMateri(materi.getId());
                            break;
                        case 2: // Lihat
                            Toast.makeText(this, "Judul: " + materi.getJudul(), Toast.LENGTH_SHORT).show();
                            break;
                    }
                })
                .show();
    }

    private void deleteMateri(int id) {
        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi")
                .setMessage("Hapus materi ini?")
                .setPositiveButton("Ya", (dialog, which) -> {
                    int result = dbHelper.deleteMateri(id);
                    if (result > 0) {
                        Toast.makeText(this, "Materi berhasil dihapus", Toast.LENGTH_SHORT).show();
                        loadMateri();
                    }
                })
                .setNegativeButton("Tidak", null)
                .show();
    }

    private void logout() {
        sessionManager.logout();
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadMateri();
    }
}