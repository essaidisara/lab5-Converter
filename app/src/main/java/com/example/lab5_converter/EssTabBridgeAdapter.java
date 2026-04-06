package com.example.lab5_converter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class EssTabBridgeAdapter extends FragmentStateAdapter {

    public EssTabBridgeAdapter(@NonNull FragmentActivity fa) {
        super(fa);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == 0) {
            return new EssHeatLabFragment();
        } else {
            return new EssRouteLabFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}