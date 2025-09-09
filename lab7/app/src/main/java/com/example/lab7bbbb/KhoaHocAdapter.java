package com.example.lab7bbbb;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;

public class KhoaHocAdapter extends RecyclerView.Adapter<KhoaHocAdapter.KhoaHocViewHolder> {
    private Context context;
    private List<KhoaHocDTO> list;
    private FirebaseFirestore db;

    public KhoaHocAdapter(Context context, List<KhoaHocDTO> list) {
        this.context = context;
        this.list = list;
        this.db = FirebaseFirestore.getInstance();
    }

    @NonNull
    @Override
    public KhoaHocViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = ((Activity) context).getLayoutInflater();
        View view = inflater.inflate(R.layout.row_list, parent, false);
        return new KhoaHocViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull KhoaHocViewHolder holder, int position) {
        KhoaHocDTO khoaHocDTO = list.get(position);
        holder.tvTitle.setText(khoaHocDTO.getTitle());
        holder.tvDate.setText(khoaHocDTO.getDate());

        holder.chkbock.setChecked(khoaHocDTO.getStatus() == 1);

        holder.btn_delete.setOnClickListener(v -> deleteKhoaHoc(khoaHocDTO));
        holder.btn_update.setOnClickListener(v -> updateKhoaHoc(khoaHocDTO));
        holder.chkbock.setOnCheckedChangeListener((buttonView, isChecked) -> {
            khoaHocDTO.setStatus(isChecked ? 1 : 0);
            updateKhoaHocStatus(khoaHocDTO);
        });
    }

    @Override
    public int getItemCount() {
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    private void deleteKhoaHoc(KhoaHocDTO khoaHocDTO) {
        db.collection("ToDoList").document(khoaHocDTO.getId())
                .delete()
                .addOnSuccessListener(aVoid -> {
                    list.remove(khoaHocDTO);
                    notifyDataSetChanged();
                    Toast.makeText(context, "Xóa thành công!", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> Toast.makeText(context, "Lỗi khi xóa: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    private void updateKhoaHoc(KhoaHocDTO khoaHocDTO) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Cập nhật công việc");

        View viewInflated = LayoutInflater.from(context).inflate(R.layout.item_update, (ViewGroup) ((Activity) context).findViewById(android.R.id.content), false);
        final EditText inputTitle = viewInflated.findViewById(R.id.edt_Title_up);
        final EditText inputContent = viewInflated.findViewById(R.id.edt_content_up);
        final EditText inputDate = viewInflated.findViewById(R.id.edt_date_up);
        final EditText inputType = viewInflated.findViewById(R.id.edt_type_up);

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
                    .set(khoaHocDTO.convertHashMap())
                    .addOnSuccessListener(aVoid -> {
                        notifyDataSetChanged();
                        Toast.makeText(context, "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
                    })
                    .addOnFailureListener(e -> Toast.makeText(context, "Lỗi khi cập nhật: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        });

        builder.setNegativeButton(android.R.string.cancel, (dialog, which) -> dialog.cancel());

        builder.show();
    }

    private void updateKhoaHocStatus(KhoaHocDTO khoaHocDTO) {
        db.collection("ToDoList").document(khoaHocDTO.getId())
                .update("STATUS", khoaHocDTO.getStatus())
                .addOnSuccessListener(aVoid -> Toast.makeText(context, "Cập nhật trạng thái thành công!", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e -> Toast.makeText(context, "Lỗi khi cập nhật trạng thái: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    class KhoaHocViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDate;
        ImageView btn_delete, btn_update;
        CheckBox chkbock;

        public KhoaHocViewHolder(View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.txttitle);
            tvDate = itemView.findViewById(R.id.txt_date);
            btn_delete = itemView.findViewById(R.id.btn_delete);
            btn_update = itemView.findViewById(R.id.btn_update);
            chkbock = itemView.findViewById(R.id.chkbock);
        }
    }
}
