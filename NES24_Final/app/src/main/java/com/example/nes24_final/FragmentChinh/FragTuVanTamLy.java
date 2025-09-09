package com.example.nes24_final.FragmentChinh;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.example.nes24_final.Adapter.AdapterPager;
import com.example.nes24_final.Adapter.AdapterPagerTuVan;
import com.example.nes24_final.R;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class FragTuVanTamLy extends Fragment {
    ViewPager2 pager2;
    TabLayout tabLayout;
    AdapterPagerTuVan adapterPagerTuVan;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {


        return inflater.inflate(R.layout.fragment_collection_tuvantamly,container,false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        pager2 = view.findViewById(R.id.page01);
        tabLayout = view.findViewById(R.id.tablayout);
        //tao adapter
        adapterPagerTuVan = new AdapterPagerTuVan(this);
        pager2.setAdapter(adapterPagerTuVan);

        TabLayoutMediator mediator = new TabLayoutMediator(tabLayout, pager2,
                new TabLayoutMediator.TabConfigurationStrategy() {
                    @Override
                    public void onConfigureTab(@NonNull TabLayout.Tab tab, int i) {
                        // cau hinh cho tab viet o day
                        switch (i){
                            case 0:
                                tab.setText("Gửi Tư Vấn");
                                break;
                            case 1:
                                tab.setText("Nhận Phản Hồi");
                                break;
                        }
                    }
                }
        );
        mediator.attach();
    }
}
