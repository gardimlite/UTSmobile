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

public class KontakFragment extends Fragment {

    private RecyclerView recyclerView;
    private KontakAdapter adapter;
    private ArrayList<Kontak> kontakArrayList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_kontak, container, false);

        // Siapkan data statis
        addData();

        recyclerView = view.findViewById(R.id.rv_kontak);
        adapter = new KontakAdapter(kontakArrayList);

        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(requireContext());
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);

        return view;
    }

    private void addData() {
        kontakArrayList = new ArrayList<>();
        // Tambahkan 15 data kontak statis
        // Pastikan Anda memiliki gambar `ic_person` atau gambar lain di `res/drawable`
        kontakArrayList.add(new Kontak("Andi Pratama", "081234567890", R.drawable.ic_person));
        kontakArrayList.add(new Kontak("Bunga Citra", "081234567891", R.drawable.ic_person));
        kontakArrayList.add(new Kontak("Candra Wijaya", "081234567892", R.drawable.ic_person));
        kontakArrayList.add(new Kontak("Dewi Lestari", "081234567893", R.drawable.ic_person));
        kontakArrayList.add(new Kontak("Eko Santoso", "081234567894", R.drawable.ic_person));
        kontakArrayList.add(new Kontak("Fitriani", "081234567895", R.drawable.ic_person));
        kontakArrayList.add(new Kontak("Gita Gutawa", "081234567896", R.drawable.ic_person));
        kontakArrayList.add(new Kontak("Hadi Susanto", "081234567897", R.drawable.ic_person));
        kontakArrayList.add(new Kontak("Indah Permata", "081234567898", R.drawable.ic_person));
        kontakArrayList.add(new Kontak("Joko Anwar", "081234567899", R.drawable.ic_person));
        kontakArrayList.add(new Kontak("Kartika Sari", "081234567880", R.drawable.ic_person));
        kontakArrayList.add(new Kontak("Lukman Sardi", "081234567881", R.drawable.ic_person));
        kontakArrayList.add(new Kontak("Maya Estianty", "081234567882", R.drawable.ic_person));
        kontakArrayList.add(new Kontak("Nadia Putri", "081234567883", R.drawable.ic_person));
        kontakArrayList.add(new Kontak("Omar Daniel", "081234567884", R.drawable.ic_person));
    }
}
