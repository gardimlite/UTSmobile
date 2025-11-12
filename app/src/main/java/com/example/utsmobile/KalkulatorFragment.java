package com.example.utsmobile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class KalkulatorFragment extends Fragment implements View.OnClickListener {

    private TextView tvHasil;
    private double operand1 = Double.NaN;
    private String operator;
    private boolean isNewInput = true;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_kalkulator, container, false);
        tvHasil = view.findViewById(R.id.tv_hasil);

        // Menghubungkan OnClickListener ke semua tombol
        // Tombol Angka
        view.findViewById(R.id.btn_0).setOnClickListener(this);
        view.findViewById(R.id.btn_1).setOnClickListener(this);
        view.findViewById(R.id.btn_2).setOnClickListener(this);
        view.findViewById(R.id.btn_3).setOnClickListener(this);
        view.findViewById(R.id.btn_4).setOnClickListener(this);
        view.findViewById(R.id.btn_5).setOnClickListener(this);
        view.findViewById(R.id.btn_6).setOnClickListener(this);
        view.findViewById(R.id.btn_7).setOnClickListener(this);
        view.findViewById(R.id.btn_8).setOnClickListener(this);
        view.findViewById(R.id.btn_9).setOnClickListener(this);
        view.findViewById(R.id.btn_koma).setOnClickListener(this);

        // Tombol Operasi
        view.findViewById(R.id.btn_tambah).setOnClickListener(this);
        view.findViewById(R.id.btn_kurang).setOnClickListener(this);
        view.findViewById(R.id.btn_kali).setOnClickListener(this);
        view.findViewById(R.id.btn_bagi).setOnClickListener(this);
        view.findViewById(R.id.btn_akar).setOnClickListener(this);
        view.findViewById(R.id.btn_kuadrat).setOnClickListener(this);

        // Tombol Fungsi
        view.findViewById(R.id.btn_clear).setOnClickListener(this);
        view.findViewById(R.id.btn_sama_dengan).setOnClickListener(this);

        return view;
    }

    @Override
    public void onClick(View view) {
        int id = view.getId();

        // Menggunakan if-else if untuk mengarahkan ke method yang tepat
        if (id == R.id.btn_0 || id == R.id.btn_1 || id == R.id.btn_2 || id == R.id.btn_3 || id == R.id.btn_4 ||
                id == R.id.btn_5 || id == R.id.btn_6 || id == R.id.btn_7 || id == R.id.btn_8 || id == R.id.btn_9 ||
                id == R.id.btn_koma) {
            onDigit(view);
        } else if (id == R.id.btn_tambah || id == R.id.btn_kurang || id == R.id.btn_kali || id == R.id.btn_bagi ||
                id == R.id.btn_akar || id == R.id.btn_kuadrat) {
            onOperator(view);
        } else if (id == R.id.btn_clear) {
            onClear();
        } else if (id == R.id.btn_sama_dengan) {
            onEqual();
        }
    }

    private void onDigit(View view) {
        Button button = (Button) view;
        String digit = button.getText().toString();

        if (digit.equals(".") && tvHasil.getText().toString().contains(".")) {
            return; // Mencegah ada banyak titik desimal
        }

        if (isNewInput) {
            tvHasil.setText(digit);
            isNewInput = false;
        } else {
            tvHasil.append(digit);
        }
    }

    private void onOperator(View view) {
        Button button = (Button) view;
        String op = button.getText().toString();

        if (!isNewInput) {
            calculate();
        }

        operator = op;
        String currentText = tvHasil.getText().toString();

        // Handle operasi instan seperti akar dan kuadrat
        if (op.equals("√")) {
            try {
                double value = Double.parseDouble(currentText);
                double result = Math.sqrt(value);
                tvHasil.setText(formatResult(result));
                operand1 = result;
            } catch (NumberFormatException e) {
                // Handle error jika text tidak valid
            }
            isNewInput = true;
            return;
        } else if (op.equals("x²")) {
            try {
                double value = Double.parseDouble(currentText);
                double result = value * value;
                tvHasil.setText(formatResult(result));
                operand1 = result;
            } catch (NumberFormatException e) {
                // Handle error
            }
            isNewInput = true;
            return;
        }

        try {
            operand1 = Double.parseDouble(currentText);
        } catch (NumberFormatException e) {
            operand1 = Double.NaN;
        }
        isNewInput = true;
    }

    private void onClear() {
        tvHasil.setText("0");
        operand1 = Double.NaN;
        operator = null;
        isNewInput = true;
    }

    private void onEqual() {
        if (operator == null || isNewInput) {
            return;
        }
        calculate();
        operator = null; // Reset operator setelah sama dengan
    }

    private void calculate() {
        if (Double.isNaN(operand1) || operator == null) {
            return;
        }

        double operand2;
        try {
            operand2 = Double.parseDouble(tvHasil.getText().toString());
        } catch (NumberFormatException e) {
            return;
        }

        double result = 0.0;

        switch (operator) {
            case "+":
                result = operand1 + operand2;
                break;
            case "-":
                result = operand1 - operand2;
                break;
            case "*":
                result = operand1 * operand2;
                break;
            case "/":
                if (operand2 != 0) {
                    result = operand1 / operand2;
                } else {
                    tvHasil.setText("Error");
                    isNewInput = true;
                    return;
                }
                break;
        }
        tvHasil.setText(formatResult(result));
        operand1 = result;
        isNewInput = true;
    }

    // Method helper untuk format hasil (menghilangkan .0 jika bilangan bulat)
    private String formatResult(double number) {
        if (number == (long) number) {
            return String.format(java.util.Locale.US, "%d", (long) number);
        } else {
            return String.valueOf(number);
        }
    }
}
