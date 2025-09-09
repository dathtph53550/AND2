package com.example.thithu1;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.thithu1.Tab.FragmentDanhSach;
import com.example.thithu1.Tab.FragmentThongTin;

public class AdapterPager extends FragmentStateAdapter {

    FragmentDanhSach fragmentDanhSach;
    FragmentThongTin fragmentThongTin;

    public AdapterPager(@NonNull Fragment fragment) {
        super(fragment);
        fragmentDanhSach = new FragmentDanhSach();
        fragmentThongTin = new FragmentThongTin();
    }


    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position){
            case 1:
                return fragmentDanhSach;
            default:
                return fragmentThongTin;
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
