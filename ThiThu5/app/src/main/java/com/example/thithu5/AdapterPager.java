package com.example.thithu5;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.thithu5.Tab.FragmentDatBan;
import com.example.thithu5.Tab.FragmentThongTin;

public class AdapterPager extends FragmentStateAdapter {
    FragmentDatBan fragmentDatBan;
    FragmentThongTin fragmentThongTin;

    public AdapterPager(@NonNull Fragment fragment) {
        super(fragment);
        fragmentDatBan = new FragmentDatBan();
        fragmentThongTin = new FragmentThongTin();
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position){
            case 1:
                return fragmentDatBan;
            default:
                return fragmentThongTin;
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
