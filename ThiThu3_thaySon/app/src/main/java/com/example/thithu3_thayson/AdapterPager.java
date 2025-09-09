package com.example.thithu3_thayson;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.thithu3_thayson.Fragment.DanhSachDiemDanh;
import com.example.thithu3_thayson.Fragment.ThongTinSinhVien;

public class AdapterPager extends FragmentStateAdapter {

    DanhSachDiemDanh danhSachDiemDanh;
    ThongTinSinhVien thongTinSinhVien;

    public AdapterPager(@NonNull Fragment fragment) {
        super(fragment);
        danhSachDiemDanh = new DanhSachDiemDanh();
        thongTinSinhVien = new ThongTinSinhVien();
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position){
            case 1:
                return danhSachDiemDanh;
            default:
                return thongTinSinhVien;
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
