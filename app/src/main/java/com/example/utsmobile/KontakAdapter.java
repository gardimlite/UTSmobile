package com.example.utsmobile;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class KontakAdapter extends RecyclerView.Adapter<KontakAdapter.KontakViewHolder> {

    private final ArrayList<Kontak> listKontak;

    public KontakAdapter(ArrayList<Kontak> listKontak) {
        this.listKontak = listKontak;
    }

    @NonNull
    @Override
    public KontakViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_kontak, parent, false);
        return new KontakViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull KontakViewHolder holder, int position) {
        Kontak kontak = listKontak.get(position);
        holder.namaKontak.setText(kontak.getNama());
        holder.nomorKontak.setText(kontak.getNomorTelepon());
        holder.fotoProfil.setImageResource(kontak.getFotoProfilResId());
    }

    @Override
    public int getItemCount() {
        return listKontak.size();
    }

    public static class KontakViewHolder extends RecyclerView.ViewHolder {
        CircleImageView fotoProfil;
        TextView namaKontak;
        TextView nomorKontak;

        public KontakViewHolder(@NonNull View itemView) {
            super(itemView);
            fotoProfil = itemView.findViewById(R.id.iv_kontak_foto);
            namaKontak = itemView.findViewById(R.id.tv_kontak_nama);
            nomorKontak = itemView.findViewById(R.id.tv_kontak_nomor);
        }
    }
}
