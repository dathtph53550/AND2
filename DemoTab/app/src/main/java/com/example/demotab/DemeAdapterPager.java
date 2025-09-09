package com.example.demotab;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class DemeAdapterPager extends FragmentStateAdapter {

    Frag01 frag01;
    Frag02 frag02;

    public DemeAdapterPager(@NonNull Fragment fragment) {
        super(fragment);
        frag01 = new Frag01();
        frag02 = new Frag02();
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position){
            case 1 :
                return frag02;
            default:
                return frag01;
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
