package com.example.teacher.guru;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.teacher.R;
import com.example.teacher.database.DatabaseHelper;
import com.example.teacher.models.Materi;
import java.util.List;

public class EditMateriActivity extends AppCompatActivity {
    private EditText etJudul, etDeskripsi, etKonten;
    private Spinner spinnerTipe;
    private Button btnUpdate, btnBatal;
    private DatabaseHelper dbHelper;
    private int materiId;
    private Materi materi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_materi);

        dbHelper = new DatabaseHelper(this);
        materiId = getIntent().getIntExtra("MATERI_ID", -1);

        if (materiId == -1) {
            Toast.makeText(this, "Materi tidak ditemukan", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        etJudul = findViewById(R.id.etJudul);
        etDeskripsi = findViewById(R.id.etDeskripsi);
        etKonten = findViewById(R.id.etKonten);
        spinnerTipe = findViewById(R.id.spinnerTipe);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnBatal = findViewById(R.id.btnBatal);

        // Setup spinner
        String[] tipeOptions = {"video", "pdf", "link"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, tipeOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTipe.setAdapter(adapter);

        loadMateriData();

        btnUpdate.setOnClickListener(v -> updateMateri());
        btnBatal.setOnClickListener(v -> finish());
    }

    private void loadMateriData() {
        List<Materi> semuaMateri = dbHelper.getAllMateri();
        for (Materi m : semuaMateri) {
            if (m.getId() == materiId) {
                materi = m;
                break;
            }
        }

        if (materi != null) {
            etJudul.setText(materi.getJudul());
            etDeskripsi.setText(materi.getDeskripsi());
            etKonten.setText(materi.getKonten());

            // Set spinner position
            String tipe = materi.getTipe();
            if (tipe.equals("video")) spinnerTipe.setSelection(0);
            else if (tipe.equals("pdf")) spinnerTipe.setSelection(1);
            else spinnerTipe.setSelection(2);
        }
    }

    private void updateMateri() {
        String judul = etJudul.getText().toString().trim();
        String deskripsi = etDeskripsi.getText().toString().trim();
        String konten = etKonten.getText().toString().trim();
        String tipe = spinnerTipe.getSelectedItem().toString();

        if (judul.isEmpty() || konten.isEmpty()) {
            Toast.makeText(this, "Judul dan konten harus diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        int result = dbHelper.updateMateri(materiId, judul, deskripsi, konten, tipe);
        if (result > 0) {
            Toast.makeText(this, "Materi berhasil diupdate", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Gagal mengupdate materi", Toast.LENGTH_SHORT).show();
        }
    }
}