package com.example.teacher.guru;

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

public class MateriAdapter extends RecyclerView.Adapter<MateriAdapter.ViewHolder> {
    private List<Materi> materiList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Materi materi);
    }

    public MateriAdapter(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setMateriList(List<Materi> materiList) {
        this.materiList = materiList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_materi_guru, parent, false);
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

        holder.itemView.setOnClickListener(v -> listener.onItemClick(materi));
    }

    @Override
    public int getItemCount() {
        return materiList != null ? materiList.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvJudul, tvDeskripsi, tvKonten, tvTipe, tvTanggal;

        ViewHolder(View itemView) {
            super(itemView);
            tvJudul = itemView.findViewById(R.id.tvJudul);
            tvDeskripsi = itemView.findViewById(R.id.tvDeskripsi);
            tvKonten = itemView.findViewById(R.id.tvKonten); // JANGAN LUPA INI!
            tvTipe = itemView.findViewById(R.id.tvTipe);
            tvTanggal = itemView.findViewById(R.id.tvTanggal);
        }
    }
}