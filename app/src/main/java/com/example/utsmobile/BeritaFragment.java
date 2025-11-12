package com.example.utsmobile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class BeritaFragment extends Fragment {

    private RecyclerView recyclerView;
    private BeritaAdapter adapter;
    private ArrayList<Berita> beritaArrayList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_berita, container, false);

        // Panggil method untuk menyiapkan data statis
        addData();

        recyclerView = view.findViewById(R.id.rv_berita);
        adapter = new BeritaAdapter(beritaArrayList);

        // Atur Layout Manager dan Adapter untuk RecyclerView
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(requireContext());
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);

        return view;
    }

    private void addData() {
        beritaArrayList = new ArrayList<>();
        // Tambahkan beberapa data berita statis
        // Ganti R.drawable.ic_news dengan gambar yang sudah Anda siapkan
        beritaArrayList.add(new Berita(
                "Perkembangan Teknologi AI di Tahun 2025",
                "Kecerdasan buatan terus menunjukkan kemajuan pesat dengan model-model baru yang lebih canggih.",
                R.drawable.ic_news));

        beritaArrayList.add(new Berita(
                "Android 16 'Baklava' Resmi Dirilis",
                "Google meluncurkan versi terbaru sistem operasi mobile-nya dengan fokus pada privasi dan integrasi AI.",
                R.drawable.ic_news));

        beritaArrayList.add(new Berita(
                "Tips Produktif Bekerja dari Rumah",
                "Simak cara-cara efektif untuk tetap produktif dan menjaga keseimbangan hidup saat bekerja dari jarak jauh.",
                R.drawable.ic_news));

        beritaArrayList.add(new Berita(
                "Pasar Saham Teknologi Menguat Tajam",
                "Investor merespon positif laporan keuangan kuartal terbaru dari perusahaan-perusahaan teknologi raksasa.",
                R.drawable.ic_news));

        beritaArrayList.add(new Berita(
                "Kompetisi E-Sports Nasional Kembali Digelar",
                "Ajang kompetisi game terbesar di Indonesia akan segera dimulai, memperebutkan total hadiah miliaran rupiah.",
                R.drawable.ic_news));
    }
}
