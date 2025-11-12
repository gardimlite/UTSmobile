package com.example.utsmobile;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.util.Calendar;
import java.text.SimpleDateFormat;
import java.util.Locale;

public class BiodataFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Menghubungkan layout XML ke fragment ini
        View view = inflater.inflate(R.layout.fragment_biodata, container, false);

        // --- Logika untuk Spinner ---
        Spinner spinnerProdi = view.findViewById(R.id.spinner_prodi);
        // Buat adapter dari array string yang kita buat di strings.xml
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.program_studi_array,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerProdi.setAdapter(adapter);

        // --- Logika untuk Date Picker ---
        Button btnDatePicker = view.findViewById(R.id.btn_datepicker);
        TextView tvSelectedDate = view.findViewById(R.id.tv_selected_date);

        btnDatePicker.setOnClickListener(v -> {
            // Dapatkan tanggal saat ini
            final Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            // Buat dialog pemilih tanggal
            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    requireContext(),
                    (viewDatePicker, selectedYear, selectedMonth, selectedDay) -> {
                        // Format tanggal yang dipilih
                        Calendar selectedDate = Calendar.getInstance();
                        selectedDate.set(selectedYear, selectedMonth, selectedDay);
                        SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy", new Locale("id", "ID"));
                        String formattedDate = sdf.format(selectedDate.getTime());

                        // Tampilkan tanggal di TextView
                        tvSelectedDate.setText(formattedDate);
                    },
                    year, month, day);

            // Tampilkan dialog
            datePickerDialog.show();
        });

        return view;
    }
}
