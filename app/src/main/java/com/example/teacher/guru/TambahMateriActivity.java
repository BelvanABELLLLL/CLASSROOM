package com.example.teacher.guru;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity; // PASTIKAN INI ADA
import com.example.teacher.R;
import com.example.teacher.auth.SessionManager;
import com.example.teacher.database.DatabaseHelper;

public class TambahMateriActivity extends AppCompatActivity { // HARUS EXTENDS AppCompatActivity
    private EditText etJudul, etDeskripsi, etKonten;
    private Spinner spinnerTipe;
    private Button btnSimpan, btnBatal;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambah_materi);

        dbHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        etJudul = findViewById(R.id.etJudul);
        etDeskripsi = findViewById(R.id.etDeskripsi);
        etKonten = findViewById(R.id.etKonten);
        spinnerTipe = findViewById(R.id.spinnerTipe);
        btnSimpan = findViewById(R.id.btnSimpan);
        btnBatal = findViewById(R.id.btnBatal);

        // Setup spinner
        String[] tipeOptions = {"video", "pdf", "link"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, tipeOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTipe.setAdapter(adapter);

        btnSimpan.setOnClickListener(v -> tambahMateri());
        btnBatal.setOnClickListener(v -> finish());
    }

    private void tambahMateri() {
        String judul = etJudul.getText().toString().trim();
        String deskripsi = etDeskripsi.getText().toString().trim();
        String konten = etKonten.getText().toString().trim();
        String tipe = spinnerTipe.getSelectedItem().toString();

        if (judul.isEmpty() || konten.isEmpty()) {
            Toast.makeText(this, "Judul dan konten harus diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        long result = dbHelper.addMateri(judul, deskripsi, konten, tipe, sessionManager.getUserId());
        if (result != -1) {
            Toast.makeText(this, "Materi berhasil ditambahkan", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Gagal menambahkan materi", Toast.LENGTH_SHORT).show();
        }
    }
}