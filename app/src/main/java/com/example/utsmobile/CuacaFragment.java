package com.example.utsmobile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class CuacaFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Cukup hubungkan layout-nya. Semua data sudah di-hardcode di XML.
        View view = inflater.inflate(R.layout.fragment_cuaca, container, false);

        // Opsional: Jika Anda ingin mengatur data dari sini
        // TextView tvSuhu = view.findViewById(R.id.tv_suhu);
        // tvSuhu.setText("30°C");

        return view;
    }
}
