package com.example.nes24_final.FragmentChinh;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nes24_final.Adapter.RecyclerBietOnAdapter;
import com.example.nes24_final.DAO.BietOnDAO;
import com.example.nes24_final.DTO.BietOn;
import com.example.nes24_final.R;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FragVietBietOn extends Fragment {

    RecyclerView rycBietOn;
    Button btnThem;
    RecyclerBietOnAdapter adapter;
    ArrayList<BietOn> list;
    BietOnDAO bietOnDAO;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_vietbieton,container,false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        //anh xa
        rycBietOn = view.findViewById(R.id.rycBietOn);
        btnThem = view.findViewById(R.id.btnAdd);
        // xu ly nut
        bietOnDAO = new BietOnDAO(getContext());
        list = bietOnDAO.getList();
        adapter = new RecyclerBietOnAdapter(getContext(),list,bietOnDAO);
        rycBietOn.setAdapter(adapter);

        btnThem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                BietOn bietOn = new BietOn();
                DialogThemBietOn(bietOn);
            }
        });




    }

    public void DialogThemBietOn(BietOn bietOn){
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        LayoutInflater inflater = ((Activity)getContext()).getLayoutInflater();
        View v = inflater.inflate(R.layout.layout_bieton_them,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();
        dialog.show();

        //anh xa
        EditText edtNgay = v.findViewById(R.id.edtNgay);
        EditText edtNoiDung = v.findViewById(R.id.edtNoiDung);
        Button btnThem = v.findViewById(R.id.btnThem);
        Button btnCancle = v.findViewById(R.id.btnCancle);

        btnThem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ngay = edtNgay.getText().toString();
                String noiDung = edtNoiDung.getText().toString();
                if(!isValidDate(ngay)){
                    Toast.makeText(getContext(), "Định dạng ngày tháng năm không phù hợp", Toast.LENGTH_SHORT).show();
                    return;
                }
                else if (noiDung.length() < 1){
                    Toast.makeText(getContext(), "Vui lòng nhập nội dung > 1 kí tự !!", Toast.LENGTH_SHORT).show();
                    return;
                }
                bietOn.setId_user(bietOn.getId());
                bietOn.setNgayGio(ngay);
                bietOn.setNoiDung(noiDung);
                int res = bietOnDAO.AddRow(bietOn);
                if(res > 0){
                    list.add(bietOn); // Thêm mục mới vào danh sách
                    rycBietOn.post(new Runnable() {
                        @Override
                        public void run() {
                            list.clear();
                            list.addAll(bietOnDAO.getList());
                            adapter.notifyItemInserted(list.size() - 1); // Cập nhật mục mới vào RecyclerView
                            rycBietOn.scrollToPosition(list.size() - 1); // Cuộn đến mục mới
                            Log.d("zzzzz", "Item được thêm ở vị trí : " + (list.size() - 1));
                        }
                    });

                    Toast.makeText(getContext(), "Them thanh cong", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                }

            }
        });

        btnCancle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
    }

    

    public boolean isValidDate(String date) {
        String regex = "^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/([0-9]{4})$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(date);
        return matcher.matches();
    }
}
