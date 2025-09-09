package com.example.baitaptab_ph53550.Adapter;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.baitaptab_ph53550.DAO.TheLoaiDAO;
import com.example.baitaptab_ph53550.DTO.TheLoai;
import com.example.baitaptab_ph53550.R;

import java.util.ArrayList;

public class TheLoaiAdapter extends RecyclerView.Adapter<TheLoaiAdapter.TheLoaiHolder>{
    Context context;
    ArrayList<TheLoai> list;
    public final TheLoaiDAO theLoaiDAO;

    public TheLoaiAdapter(Context context, ArrayList<TheLoai> list, TheLoaiDAO theLoaiDAO) {
        this.context = context;
        this.list = list;
        this.theLoaiDAO = theLoaiDAO;
    }

    @NonNull
    @Override
    public TheLoaiHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = ((Activity)context).getLayoutInflater();
        View v = inflater.inflate(R.layout.layout_recycler,parent,false);

        return new TheLoaiHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull TheLoaiHolder holder, int position) {
        TheLoai tl = list.get(position);
        holder.tvTen.setText(tl.getTenTheLoai());
        holder.btnSua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TheLoai tl = list.get(holder.getAdapterPosition());
                DialogUpdateToDo(tl);
            }
        });

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class TheLoaiHolder extends RecyclerView.ViewHolder{
        TextView tvTen;
        TextView btnSua;

        public TheLoaiHolder(@NonNull View itemView) {
            super(itemView);
            tvTen = itemView.findViewById(R.id.tvTheLoai);
            btnSua = itemView.findViewById(R.id.btnSua);
        }
    }

    public void DialogUpdateToDo(TheLoai toDoUpdate) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        LayoutInflater inflater = ((Activity) context).getLayoutInflater();
        View v = inflater.inflate(R.layout.layout_update_lab2, null);
        builder.setView(v);
        AlertDialog dialog = builder.create();

        //Anh xa
        EditText edtTheLoai = v.findViewById(R.id.edtTheLoai);
        Button btnUpdate = v.findViewById(R.id.btnUpdate);
        Button btnCancle = v.findViewById(R.id.btnCancle);

        //set du lieu len
        edtTheLoai.setText(toDoUpdate.getTenTheLoai());


        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = edtTheLoai.getText().toString();


                TheLoai toDo = new TheLoai(toDoUpdate.getId(), title);
                boolean check = theLoaiDAO.updateRow(toDo);
                if (check) {
                    if (title.length() < 3) {
                        Toast.makeText(context,
                                "Tên cân nhập ít nhất 3 ký tu va Type ít nhất 2 kí tự", Toast.LENGTH_SHORT).show();
                        return; // thoat khoi hàm
                    }

                    Toast.makeText(context, "Update thanh cong", Toast.LENGTH_SHORT).show();
                    //load lai du lieu
                    ((Activity) context).runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            list.clear();
                            list.addAll(theLoaiDAO.getList());
                            notifyDataSetChanged();
                        }
                    });

                    dialog.dismiss();
                } else
                    Toast.makeText(context, "Update that bai", Toast.LENGTH_SHORT).show();
            }
        });

        btnCancle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

}
