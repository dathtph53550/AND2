package com.example.baitaptab_ph53550;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class AdapterPager extends FragmentStateAdapter {

    Frag01 frag01;
    Frag02 frag02;
    Hinh1 hinh1;
    Hinh2 hinh2;

    public AdapterPager(@NonNull Fragment fragment) {
        super(fragment);
        frag01 = new Frag01();
        frag02 = new Frag02();
        hinh1 = new Hinh1();
        hinh2 = new Hinh2();
    }


    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position){
            case 1:
                return hinh2;
            default:
                return hinh1;
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
