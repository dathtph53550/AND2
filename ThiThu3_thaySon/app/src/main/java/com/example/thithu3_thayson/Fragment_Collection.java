package com.example.thithu3_thayson;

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

public class Fragment_Collection extends Fragment {

    TabLayout mtool;
    ViewPager2 viewPager2;
    AdapterPager adapterPager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_collection,container,false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mtool = view.findViewById(R.id.tab);
        viewPager2 = view.findViewById(R.id.page01);
        adapterPager = new AdapterPager(this);
        viewPager2.setAdapter(adapterPager);

        TabLayoutMediator mediator = new TabLayoutMediator(mtool, viewPager2,
                new TabLayoutMediator.TabConfigurationStrategy() {
                    @Override
                    public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
                        switch (position){
                            case 0:
                                tab.setText("Thong tin");
                                break;
                            case 1:
                                tab.setText("Danh Sach");
                        }
                    }
                });
        mediator.attach();
    }
}
