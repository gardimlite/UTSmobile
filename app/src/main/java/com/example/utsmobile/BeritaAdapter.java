package com.example.utsmobile;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class BeritaAdapter extends RecyclerView.Adapter<BeritaAdapter.BeritaViewHolder> {

    private final ArrayList<Berita> listBerita;

    public BeritaAdapter(ArrayList<Berita> listBerita) {
        this.listBerita = listBerita;
    }

    @NonNull
    @Override
    public BeritaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_berita, parent, false);
        return new BeritaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BeritaViewHolder holder, int position) {
        Berita berita = listBerita.get(position);
        holder.judulBerita.setText(berita.getJudul());
        holder.deskripsiBerita.setText(berita.getDeskripsi());
        holder.gambarBerita.setImageResource(berita.getGambarResId());
    }

    @Override
    public int getItemCount() {
        return listBerita.size();
    }

    public static class BeritaViewHolder extends RecyclerView.ViewHolder {
        ImageView gambarBerita;
        TextView judulBerita;
        TextView deskripsiBerita;

        public BeritaViewHolder(@NonNull View itemView) {
            super(itemView);
            gambarBerita = itemView.findViewById(R.id.iv_gambar_berita);
            judulBerita = itemView.findViewById(R.id.tv_judul_berita);
            deskripsiBerita = itemView.findViewById(R.id.tv_deskripsi_berita);
        }
    }
}
