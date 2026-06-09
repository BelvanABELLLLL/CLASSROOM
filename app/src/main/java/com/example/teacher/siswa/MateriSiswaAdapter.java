package com.example.teacher.siswa;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.teacher.R;
import com.example.teacher.models.Materi;
import java.util.List;

public class MateriSiswaAdapter extends RecyclerView.Adapter<MateriSiswaAdapter.ViewHolder> {
    private List<Materi> materiList;

    public void setMateriList(List<Materi> materiList) {
        this.materiList = materiList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_materi_siswa, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Materi materi = materiList.get(position);
        holder.tvJudul.setText(materi.getJudul());
        holder.tvDeskripsi.setText(materi.getDeskripsi());
        holder.tvTipe.setText(materi.getTipeDisplay());
        holder.tvTanggal.setText(materi.getTanggalDibuat());

        // TAMBAHKAN: Tampilkan konten/link jika ada
        if (materi.getKonten() != null && !materi.getKonten().trim().isEmpty()) {
            holder.tvKonten.setVisibility(View.VISIBLE);
            holder.tvKonten.setText(materi.getDisplayKonten());

            // Jadikan bisa diklik untuk membuka link (jika tipe link)
            if ("link".equals(materi.getTipe())) {
                holder.tvKonten.setOnClickListener(v -> {
                    try {
                        Uri uri = Uri.parse(materi.getKonten());
                        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                        v.getContext().startActivity(intent);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
            } else {
                holder.tvKonten.setOnClickListener(null);
            }
        } else {
            holder.tvKonten.setVisibility(View.GONE);
        }

        if (materi.isNew()) {
            holder.tvNew.setVisibility(View.VISIBLE);
        } else {
            holder.tvNew.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return materiList != null ? materiList.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvJudul, tvDeskripsi, tvKonten, tvTipe, tvTanggal, tvNew;

        ViewHolder(View itemView) {
            super(itemView);
            tvJudul = itemView.findViewById(R.id.tvJudul);
            tvDeskripsi = itemView.findViewById(R.id.tvDeskripsi);
            tvKonten = itemView.findViewById(R.id.tvKonten); // JANGAN LUPA INI!
            tvTipe = itemView.findViewById(R.id.tvTipe);
            tvTanggal = itemView.findViewById(R.id.tvTanggal);
            tvNew = itemView.findViewById(R.id.tvNew);
        }
    }
}