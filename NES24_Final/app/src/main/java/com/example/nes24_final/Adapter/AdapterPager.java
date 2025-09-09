package com.example.nes24_final.Adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.nes24_final.FragmentCon.FragVanDong;
import com.example.nes24_final.FragmentCon.FragVanDong2;

public class AdapterPager extends FragmentStateAdapter {

    FragVanDong fragVanDong;
    FragVanDong2 fragVanDong2;

    public AdapterPager(@NonNull Fragment fragment) {
        super(fragment);
        fragVanDong = new FragVanDong();
        fragVanDong2 = new FragVanDong2();
    }


    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position){
            case 1:
                return fragVanDong2;
            default:
                return fragVanDong;
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
