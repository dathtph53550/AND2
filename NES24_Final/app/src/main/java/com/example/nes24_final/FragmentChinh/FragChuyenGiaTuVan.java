package com.example.nes24_final.FragmentChinh;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nes24_final.Adapter.AdapterTuVan;
import com.example.nes24_final.DAO.TuVanDAO;
import com.example.nes24_final.DTO.ThongTin;
import com.example.nes24_final.DTO.TuVan;
import com.example.nes24_final.R;

import java.util.ArrayList;

public class FragChuyenGiaTuVan extends Fragment {

    RecyclerView rycTuVan;
    Button btnSapXep;
    TuVanDAO tuVanDAO;
    ArrayList<TuVan> list;
    AdapterTuVan adapterTuVan;
    String email = "";
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Bundle nhanEmail = getArguments();
        TuVan tv = new TuVan();
        if(nhanEmail != null){
            email = nhanEmail.getString("EMAIL");
            tv.setEmail(email);
        }
        email = tv.getEmail();
        return inflater.inflate(R.layout.fragment_chuyengiatuvan,container,false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        //anh xa
        rycTuVan = view.findViewById(R.id.rycTuVan);
        btnSapXep = view.findViewById(R.id.btnSapXep);
        // xu ly
        tuVanDAO = new TuVanDAO(getContext());
        int id_chuyen_gia = tuVanDAO.getIdByEmail(email);
        list = tuVanDAO.getList(id_chuyen_gia);
        adapterTuVan = new AdapterTuVan(getContext(),list,tuVanDAO);
        rycTuVan.setAdapter(adapterTuVan);

        btnSapXep.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                list = tuVanDAO.getListSapXep(id_chuyen_gia);
                adapterTuVan = new AdapterTuVan(getContext(),list,tuVanDAO);
                rycTuVan.setAdapter(adapterTuVan);
                Toast.makeText(getContext(), "Sắp xếp danh sách tư vẫn mới nhất thành công !!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
