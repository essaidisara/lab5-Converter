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

public class EssRouteLabFragment extends Fragment {

    private EditText essRouteInputField;
    private TextView essRouteOutputView;
    private RadioButton essKmToMilesOption;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_ess_route, container, false);

        essRouteInputField = v.findViewById(R.id.essRouteInputField);
        essRouteOutputView = v.findViewById(R.id.essRouteOutputView);
        essKmToMilesOption = v.findViewById(R.id.essKmToMilesOption);
        Button btn = v.findViewById(R.id.essRouteLaunchButton);

        btn.setOnClickListener(x -> {
            String val = essRouteInputField.getText().toString().trim();

            if (TextUtils.isEmpty(val)) {
                Toast.makeText(getContext(), "Enter value", Toast.LENGTH_SHORT).show();
                return;
            }

            double n = Double.parseDouble(val);
            double res;

            if (essKmToMilesOption.isChecked()) {
                res = n * 0.6214;
            } else {
                res = n / 0.6214;
            }

            essRouteOutputView.setText("Result : " + res);
        });

        return v;
    }
}