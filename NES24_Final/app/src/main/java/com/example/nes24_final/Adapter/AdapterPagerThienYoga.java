package com.example.nes24_final.Adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.nes24_final.FragmentCon.FragThien;
import com.example.nes24_final.FragmentCon.FragYoga;

public class AdapterPagerThienYoga  extends FragmentStateAdapter {

    FragThien fragThien;
    FragYoga fragYoga;

    public AdapterPagerThienYoga(@NonNull Fragment fragment) {
        super(fragment);
        fragThien = new FragThien();
        fragYoga = new FragYoga();
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position){
            case 1:
                return fragYoga;
            default:
                return fragThien;
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }


}
