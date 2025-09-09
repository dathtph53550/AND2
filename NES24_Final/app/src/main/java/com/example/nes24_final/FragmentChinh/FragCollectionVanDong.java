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
import com.example.nes24_final.R;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class FragCollectionVanDong extends Fragment {
    ViewPager2 pager2;
    TabLayout tabLayout;
    AdapterPager adapterPager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_collection_vandong,container,false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        //anh xa cac view

        pager2 = view.findViewById(R.id.page01);
        tabLayout = view.findViewById(R.id.tablayout);
        //tao adapter
        adapterPager = new AdapterPager(this);
        // gắn adapter cho ViewPage
        pager2.setAdapter(adapterPager);

        TabLayoutMediator mediator = new TabLayoutMediator(tabLayout, pager2,
                new TabLayoutMediator.TabConfigurationStrategy() {
                    @Override
                    public void onConfigureTab(@NonNull TabLayout.Tab tab, int i) {
                        // cau hinh cho tab viet o day
                        switch (i){
                            case 0:
                                tab.setText("Map");
                                break;
                            case 1:
                                tab.setText("Tính bước chân");
                                break;

                        }
                    }
                }
        );
        mediator.attach();
    }
}
