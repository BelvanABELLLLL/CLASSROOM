package com.example.teacher.siswa;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.teacher.R;
import com.example.teacher.database.DatabaseHelper;
import com.example.teacher.models.Materi;
import java.util.List;

public class LihatMateriActivity extends AppCompatActivity {
    private RecyclerView rvMateri;
    private MateriSiswaAdapter adapter;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lihat_materi);

        dbHelper = new DatabaseHelper(this);

        rvMateri = findViewById(R.id.rvMateri);

        setupRecyclerView();
        loadAllMateri();
    }

    private void setupRecyclerView() {
        rvMateri.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MateriSiswaAdapter();
        rvMateri.setAdapter(adapter);
    }

    private void loadAllMateri() {
        List<Materi> semuaMateri = dbHelper.getAllMateri();
        adapter.setMateriList(semuaMateri);
    }
}