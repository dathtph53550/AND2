package com.example.lab1_final.Adapter;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Paint;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab1_final.DAO.ToDoDao;
import com.example.lab1_final.DTO.ToDo;
import com.example.lab1_final.MainActivity;
import com.example.lab1_final.MainActivity2;
import com.example.lab1_final.R;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ToDoRecyclerViewAdapter extends RecyclerView.Adapter<ToDoRecyclerViewAdapter.ToDoHolder>{

    Context context;
    ArrayList<ToDo> list;
    private FirebaseFirestore db;
    String TAG = "zzzzzzz";

    public ToDoRecyclerViewAdapter(Context context, ArrayList<ToDo> list) {
        this.context = context;
        this.list = list;
        this.db = db;
    }

    @NonNull
    @Override
    public ToDoHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = ((Activity)context).getLayoutInflater();
        View v = inflater.inflate(R.layout.layout_lab2,parent,false);
        return new ToDoHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ToDoHolder holder, int position) {
        Log.d(TAG, "onBindViewHolder: " + position);
        ToDo toDo = list.get(position);
        holder.tvTitle.setText(toDo.getTitle());
        holder.tvDate.setText(toDo.getDate());


        holder.chkStatus.setChecked(toDo.getStatus() == 1);

        holder.imgDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteKhoaHoc(toDo);
            }
        });

        holder.imgUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateKhoaHoc(toDo);
            }
        });

        holder.chkStatus.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                toDo.setStatus(isChecked ? 1 : 0);
                updateKhoaHocStatus(toDo);
            }
        });


//        holder.imgDelete.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                AlertDialog.Builder builder = new AlertDialog.Builder(context);
//                builder.setTitle("Cảnh Báo");
//                builder.setIcon(R.drawable.warning);
//                builder.setMessage("Bạn có chắc chắn muốn xoá công việc này không ?");
//                builder.setCancelable(false);
//
//                builder.setPositiveButton("Có", new DialogInterface.OnClickListener() {
//                    @Override
//                    public void onClick(DialogInterface dialog, int which) {
//                        String id = list.get(holder.getAdapterPosition()).getId();
//                        boolean check = toDoDao.deleteToDo(Integer.parseInt(id));
//                        if(check){
//                            Toast.makeText(context, "Xoa Thanh cong", Toast.LENGTH_SHORT).show();
////                            list.clear();
////                            list = toDoDao.getList();
////                            notifyDataSetChanged();
//
//                            list.remove(holder.getAdapterPosition());
//                            notifyItemRemoved(holder.getAdapterPosition());
//                        }
//                        else{
//                            Toast.makeText(context, "Xoa That Bai", Toast.LENGTH_SHORT).show();
//                        }
//                    }
//                });
//
//                builder.setNegativeButton("Không", new DialogInterface.OnClickListener() {
//                    @Override
//                    public void onClick(DialogInterface dialog, int which) {
//                        dialog.dismiss();
//                    }
//                });
//
//                AlertDialog alertDialog = builder.create();
//                alertDialog.show();
////                int id = list.get(holder.getAdapterPosition()).getId();
////                boolean check = toDoDao.deleteToDo(id);
////                if(check){
////                    Toast.makeText(context, "Xoa Thanh cong", Toast.LENGTH_SHORT).show();
////                    list.clear();
////                    list = toDoDao.getList();
////                    notifyItemRemoved(holder.getAdapterPosition());
////                }
////                else{
////                    Toast.makeText(context, "Xoa That Bai", Toast.LENGTH_SHORT).show();
////                }
//
//            }
//
//
//        });
//
//
//
//        holder.imgUpdate.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                ToDo toDo = list.get(holder.getAdapterPosition());
//                DialogUpdateToDo(toDo);
//            }
//        });

//        holder.chkStatus.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
//            @Override
//            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
//                String id = list.get(holder.getAdapterPosition()).getId();
//                boolean check_result = toDoDao.updateStatus(Integer.parseInt(id),holder.chkStatus.isChecked());
//                if(check_result){
//                    Toast.makeText(context, "Da update Status Thanh Cong", Toast.LENGTH_SHORT).show();
//                    list.clear();
//                    list.addAll( toDoDao.getList());
//                    notifyDataSetChanged();
//                }else
//                    Toast.makeText(context, "Update That Bai", Toast.LENGTH_SHORT).show();
//            }
//        });
/*
        */


    }

//    public void DialogUpdateToDo(ToDo toDoUpdate){
//        AlertDialog.Builder builder = new AlertDialog.Builder(context);
//        LayoutInflater inflater = ((Activity)context).getLayoutInflater();
//        View v = inflater.inflate(R.layout.layout_update_lab2,null);
//        builder.setView(v);
//        AlertDialog dialog = builder.create();
//
//        //Anh xa
//        EditText edtTitle = v.findViewById(R.id.edtTitle);
//        EditText editContent = v.findViewById(R.id.edtContent);
//        EditText edtDate = v.findViewById(R.id.edtDate);
//        EditText edtType = v.findViewById(R.id.edtType);
//        Button btnUpdate = v.findViewById(R.id.btnUpdate);
//        Button btnCancle = v.findViewById(R.id.btnCancle);
//
//        //set du lieu len
//        edtTitle.setText(toDoUpdate.getTitle());
//        editContent.setText(toDoUpdate.getContent());
//        edtDate.setText(toDoUpdate.getDate());
//        edtType.setText(toDoUpdate.getType());
//
//        edtType.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                String[] mucDoCongViec = {"Khó","Bình Thường","Dễ"};
//                AlertDialog.Builder builder = new AlertDialog.Builder(context);
//                builder.setTitle("Chon Muc Do Cong Viec");
//                builder.setItems(mucDoCongViec, new DialogInterface.OnClickListener() {
//                    @Override
//                    public void onClick(DialogInterface dialog, int which) {
//                        edtType.setText(mucDoCongViec[which]);
//                    }
//                });
//                AlertDialog alertDialog = builder.create();
//                alertDialog.show();
//            }
//        });
//
//        btnUpdate.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                String title = edtTitle.getText().toString();
//                String content = editContent.getText().toString();
//                String date = edtDate.getText().toString();
//                String type = edtType.getText().toString();
//
//                ToDo toDo = new ToDo(toDoUpdate.getId(),title,content,date,type,toDoUpdate.getStatus());
//                boolean check = toDoDao.updateRow(toDo);
//                if(check){
//                    if(title.length() < 3 || content.length() < 3  || type.length() <= 1 ){
//                        Toast.makeText(context,
//                                "Tên cân nhập ít nhất 3 ký tu va Type ít nhất 2 kí tự", Toast.LENGTH_SHORT).show();
//                        return; // thoat khoi hàm
//                    }
//                    if(!isValidDate(edtDate.getText().toString())){
//                        Toast.makeText(context, "Định dạng ngày tháng năm không phù hợp", Toast.LENGTH_SHORT).show();
//                        return;
//                    }
//
//                    //load lai du lieu
//                    ((Activity) context).runOnUiThread(new Runnable() {
//                        @Override
//                        public void run() {
//                            list.clear();
//                            list.addAll(toDoDao.getList());
//                            notifyDataSetChanged();
//                        }
//                    });
//
//                    dialog.dismiss();
//                }
//                else
//                    Toast.makeText(context, "Update that bai", Toast.LENGTH_SHORT).show();
//            }
//        });
//
//        btnCancle.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                dialog.dismiss();
//            }
//        });
//        dialog.show();
//    }

    private void deleteKhoaHoc(ToDo khoaHocDTO) {
        db.collection("ToDoList").document(khoaHocDTO.getId())
                .delete()
                .addOnSuccessListener(aVoid -> {
                    list.remove(khoaHocDTO);
                    notifyDataSetChanged();
                    Toast.makeText(context, "Xóa thành công!", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> Toast.makeText(context, "Lỗi khi xóa: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    private void updateKhoaHoc(ToDo khoaHocDTO) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Cập nhật công việc");

        View viewInflated = LayoutInflater.from(context).inflate(R.layout.layout_update_lab2, (ViewGroup) ((Activity) context).findViewById(android.R.id.content), false);
        final EditText inputTitle = viewInflated.findViewById(R.id.edtTitle);
        final EditText inputContent = viewInflated.findViewById(R.id.edtContent);
        final EditText inputDate = viewInflated.findViewById(R.id.edtDate);
        final EditText inputType = viewInflated.findViewById(R.id.edtType);

        inputTitle.setText(khoaHocDTO.getTitle());
        inputContent.setText(khoaHocDTO.getContent());
        inputDate.setText(khoaHocDTO.getDate());
        inputType.setText(khoaHocDTO.getType());

        builder.setView(viewInflated);

        builder.setPositiveButton(android.R.string.ok, (dialog, which) -> {
            dialog.dismiss();

            String newTitle = inputTitle.getText().toString();
            String newContent = inputContent.getText().toString();
            String newDate = inputDate.getText().toString();
            String newType = inputType.getText().toString();

            khoaHocDTO.setTitle(newTitle);
            khoaHocDTO.setContent(newContent);
            khoaHocDTO.setDate(newDate);
            khoaHocDTO.setType(newType);

            db.collection("ToDoList").document(khoaHocDTO.getId())
                    .set(khoaHocDTO.converHashMap())
                    .addOnSuccessListener(aVoid -> {
                        notifyDataSetChanged();
                        Toast.makeText(context, "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
                    })
                    .addOnFailureListener(e -> Toast.makeText(context, "Lỗi khi cập nhật: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        });

        builder.setNegativeButton(android.R.string.cancel, (dialog, which) -> dialog.cancel());

        builder.show();
    }

    private void updateKhoaHocStatus(ToDo khoaHocDTO) {
        db.collection("ToDoList").document(khoaHocDTO.getId())
                .update("STATUS", khoaHocDTO.getStatus())
                .addOnSuccessListener(aVoid -> Toast.makeText(context, "Cập nhật trạng thái thành công!", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e -> Toast.makeText(context, "Lỗi khi cập nhật trạng thái: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }


    @Override
    public int getItemCount() {
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    class ToDoHolder extends RecyclerView.ViewHolder{
        TextView tvTitle,tvDate;
        ImageView imgUpdate,imgDelete;
        CheckBox chkStatus;
        public ToDoHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDate = itemView.findViewById(R.id.tvDate);
            imgUpdate = itemView.findViewById(R.id.imgUpdate);
            imgDelete = itemView.findViewById(R.id.imgDelete);
            chkStatus = itemView.findViewById(R.id.chkStatus);
        }
    }
    public boolean isValidDate(String date) {
        String regex = "^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/([0-9]{4})$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(date);
        return matcher.matches();
    }
}
