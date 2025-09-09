package com.example.nes24_final.Adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.nes24_final.FragmentCon.FragGuiTuVan;
import com.example.nes24_final.FragmentCon.FragNhanPhanHoi;

public class AdapterPagerTuVan extends FragmentStateAdapter {

    FragGuiTuVan fragGuiTuVan;
    FragNhanPhanHoi fragNhanPhanHoi;

    public AdapterPagerTuVan(@NonNull Fragment fragment ){
        super(fragment);
        fragGuiTuVan = new FragGuiTuVan();
        fragNhanPhanHoi = new FragNhanPhanHoi();
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position){
            case 1:
                return fragNhanPhanHoi;
            default:
                return fragGuiTuVan;
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
