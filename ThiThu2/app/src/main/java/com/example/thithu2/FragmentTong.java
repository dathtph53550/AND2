package com.example.thithu2;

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

public class FragmentTong extends Fragment {

    ViewPager2 pager2;
    TabLayout tabLayout;
    AdapterPager adapterPager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_tong,container,false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        //anh xa
        pager2 = view.findViewById(R.id.page01);
        tabLayout = view.findViewById(R.id.tablayout);
        adapterPager = new AdapterPager(this);
        pager2.setAdapter(adapterPager);

        TabLayoutMediator mediator = new TabLayoutMediator(tabLayout, pager2,
                new TabLayoutMediator.TabConfigurationStrategy() {
                    @Override
                    public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
                        switch (position){
                            case 0:
                                tab.setText("Thong Tin");
                                break;
                            case 1:
                                tab.setText("Danh Sach");
                                break;
                        }
                    }

                });
        mediator.attach();


    }
}
