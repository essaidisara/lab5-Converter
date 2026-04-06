package com.example.lab5_converter;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class EssHeatLabFragment extends Fragment {

    private EditText essHeatInputField;
    private TextView essHeatOutputView;
    private RadioButton essCelsiusToFahrOption;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_ess_heat, container, false);

        essHeatInputField = v.findViewById(R.id.essHeatInputField);
        essHeatOutputView = v.findViewById(R.id.essHeatOutputView);
        essCelsiusToFahrOption = v.findViewById(R.id.essCelsiusToFahrOption);
        Button btn = v.findViewById(R.id.essHeatLaunchButton);

        btn.setOnClickListener(x -> {
            String val = essHeatInputField.getText().toString().trim();

            if (TextUtils.isEmpty(val)) {
                Toast.makeText(getContext(), "Enter value", Toast.LENGTH_SHORT).show();
                return;
            }

            double n = Double.parseDouble(val);
            double res;

            if (essCelsiusToFahrOption.isChecked()) {
                res = (1.8 * n) + 32;
            } else {
                res = (n - 32) / 1.8;
            }

            essHeatOutputView.setText("Result : " + res);
        });

        return v;
    }
}