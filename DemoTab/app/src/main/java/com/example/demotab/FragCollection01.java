package com.example.demotab;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class FragCollection01 extends Fragment {
    ViewPager2 pager2;
    TabLayout tabLayout;
    DemeAdapterPager adapterPager;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.layout_frag_collection01,container,false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        //anh xa cac view

        pager2 = view.findViewById(R.id.page01);
        tabLayout = view.findViewById(R.id.tablayout);
        //tao adapter
        adapterPager = new DemeAdapterPager(this);
        // gắn adapter cho ViewPage
        pager2.setAdapter(adapterPager);

        // vào layout activity nhúng fragment

        //hiển thị tab
        TabLayoutMediator mediator = new TabLayoutMediator(tabLayout, pager2,
                new TabLayoutMediator.TabConfigurationStrategy() {
                    @Override
                    public void onConfigureTab(@NonNull TabLayout.Tab tab, int i) {
                        // cau hinh cho tab viet o day
                        switch (i){
                            case 0:
                                tab.setText("Tab so 1");
                                break;
                            case 1:
                                tab.setText("Tab so 2");
                                break;

                        }
                    }
                }
        );
        mediator.attach();
    }
}
