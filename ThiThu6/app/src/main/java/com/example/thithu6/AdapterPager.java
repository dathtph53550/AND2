package com.example.thithu6;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.thithu6.Tab.FragmentDanhSachNV;
import com.example.thithu6.Tab.FragmentThongTin;

public class AdapterPager extends FragmentStateAdapter {

    FragmentDanhSachNV fragmentDanhSachNV;
    FragmentThongTin fragmentThongTin;
    public AdapterPager(@NonNull Fragment fragment) {
        super(fragment);
        fragmentDanhSachNV = new FragmentDanhSachNV();
        fragmentThongTin = new FragmentThongTin();
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position){
            case 1:
                return fragmentDanhSachNV;
            default:
                return fragmentThongTin;
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
