package com.example.lab5_converter;

import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private TabLayout essTabSwitcher;
    private ViewPager2 essSlideBoard;
    private EssTabBridgeAdapter essBridgeAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        essTabSwitcher = findViewById(R.id.essTabSwitcher);
        essSlideBoard = findViewById(R.id.essSlideBoard);

        essBridgeAdapter = new EssTabBridgeAdapter(this);
        essSlideBoard.setAdapter(essBridgeAdapter);

        new TabLayoutMediator(essTabSwitcher, essSlideBoard,
                (tab, position) -> tab.setText(position == 0 ? "Temperature" : "Distance")
        ).attach();

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Quitter")
                        .setMessage("Voulez-vous quitter l'application ?")
                        .setPositiveButton("Oui", (d, w) -> finish())
                        .setNegativeButton("Non", null)
                        .show();
            }
        });
    }
}