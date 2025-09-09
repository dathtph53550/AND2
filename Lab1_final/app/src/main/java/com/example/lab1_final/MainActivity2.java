package com.example.lab1_final;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.util.SparseBooleanArrayKt;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab1_final.Adapter.ToDoAdapter;
import com.example.lab1_final.Adapter.ToDoRecyclerViewAdapter;
import com.example.lab1_final.DAO.ToDoDao;
import com.example.lab1_final.DTO.ToDo;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.ktx.Firebase;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MainActivity2 extends AppCompatActivity {

    RecyclerView rcToDo;
    ToDoDao toDoDao;
    ToDoRecyclerViewAdapter adapter;
    ArrayList<ToDo> list;
    String TAG = "zzzzzzzzzz";
    ToDo CrurrentToDo = null;
    FirebaseFirestore db ;

    FirebaseFirestore database;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
//        //anh xa
        FirebaseApp.initializeApp(this);
        db  = FirebaseFirestore.getInstance();

        EditText edtTitle = findViewById(R.id.edtTitle);
        EditText edtContent = findViewById(R.id.edtContent);
        EditText edtDate = findViewById(R.id.edtDate);
        EditText edtType = findViewById(R.id.edtType);
        Button btnAdd = findViewById(R.id.btnAdd);
        rcToDo = findViewById(R.id.rcToDo);
        toDoDao = new ToDoDao(this);
        list = toDoDao.getList();
        adapter = new ToDoRecyclerViewAdapter(this,list);
        rcToDo.setAdapter(adapter);

        ListenFirebaseFirestore();

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = edtTitle.getText().toString();
                String content = edtContent.getText().toString();
                String date = edtDate.getText().toString();
                String type = edtType.getText().toString();
                if (title.isEmpty() || content.isEmpty() || date.isEmpty() || type.isEmpty()) {
                    Toast.makeText(MainActivity2.this, "Ban can nhap du thong tin", Toast.LENGTH_SHORT).show();
                    return;
                }
                SimpleDateFormat sp = new SimpleDateFormat("dd/MM/yyyy");
                try {
                    sp.parse(date);
                } catch (Exception e) {
                    Toast.makeText(MainActivity2.this, "Ngay khong hop le", Toast.LENGTH_SHORT).show();
                    return;
                }

                String id = UUID.randomUUID().toString();
                ToDo khoaHoc = new ToDo(id, title, content, date, type, 0);
                HashMap<String, Object> hashMap = khoaHoc.converHashMap();

                // Save to Firestore
                db.collection("ToDoList").document(id)
                        .set(hashMap)
                        .addOnSuccessListener(aVoid -> {
                            Toast.makeText(MainActivity2.this, "Data added successfully!", Toast.LENGTH_SHORT).show();
                            // Optionally, clear the input fields
                            edtTitle.setText("");
                            edtContent.setText("");
                            edtDate.setText("");
                            edtType.setText("");
                        })
                        .addOnFailureListener(e -> Toast.makeText(MainActivity2.this, "Error adding data: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        });



//        btnAdd.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
////                String title = edtTitle.getText().toString();
////                String content = edtContent.getText().toString();
////                String date = edtDate.getText().toString();
////                String type = edtType.getText().toString();
////                if(title.length() < 3 || content.length() < 3  || type.length() <= 1 ){
////                    Toast.makeText(MainActivity2.this,
////                            "Tên cân nhập ít nhất 3 ký tu va Type ít nhất 2 kí tự", Toast.LENGTH_SHORT).show();
////                    return; // thoat khoi hàm
////                }
////                if(!isValidDate(edtDate.getText().toString())){
////                    Toast.makeText(MainActivity2.this, "Định dạng ngày tháng năm không phù hợp", Toast.LENGTH_SHORT).show();
////                    return;
////                }
////                ToDo toDo = new ToDo();
////                toDo.setTitle(title);
////                toDo.setContent(content);
////                toDo.setDate(date);
////                toDo.setType(type);
////                toDo.setStatus(0);
////
////
////
////                int res = toDoDao.AddRow(toDo);
////                if(res > 0){
//////                    rcToDo.post(new Runnable() {
//////                        @Override
//////                        public void run() {
//////                            list.clear();
//////                            list.addAll(toDoDao.getList());
//////                            adapter.notifyDataSetChanged();
//////                        }
//////                    })
////                    list.add(toDo); // Thêm mục mới vào danh sách
////                    rcToDo.post(new Runnable() {
////                        @Override
////                        public void run() {
////                            list.clear();
////                            list.addAll(toDoDao.getList());
////                            adapter.notifyItemInserted(list.size() - 1); // Cập nhật mục mới vào RecyclerView
////                            rcToDo.scrollToPosition(list.size() - 1); // Cuộn đến mục mới
////                            Log.d(TAG, "Item được thêm ở vị trí : " + (list.size() - 1));
////                        }
////                    });
////
////                    Toast.makeText(MainActivity2.this, "Them thanh cong", Toast.LENGTH_SHORT).show();
////                }else{
////                    Toast.makeText(MainActivity2.this,
////                            "Lỗi thêm, hãy kiểm tra trùng lặp...", Toast.LENGTH_SHORT).show();
////                }
//
//            }
//        });

//        btnAdd.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                database = FirebaseFirestore.getInstance();
//
//                String title = edtTitle.getText().toString();
//                String content = edtContent.getText().toString();
//                String date = edtDate.getText().toString();
//                String type = edtType.getText().toString();
//
//                String id = UUID.randomUUID().toString();
//                ToDo toDo = new ToDo(id,title,content,date,type,0);
//                HashMap<String, Object> mapTodo = toDo.converHashMap();
//
//
//                database.collection("ToDoList").document(id)
//                        .set(mapTodo)
//                        .addOnSuccessListener(new OnSuccessListener<Void>() {
//                            @Override
//                            public void onSuccess(Void unused) {
//                                Toast.makeText(MainActivity2.this, "Thêm công việc thành công !!", Toast.LENGTH_SHORT).show();
//                            }
//                        }).addOnFailureListener(new OnFailureListener() {
//                            @Override
//                            public void onFailure(@NonNull Exception e) {
//                                Toast.makeText(MainActivity2.this, "Thất bại", Toast.LENGTH_SHORT).show();
//                            }
//                        });
//            }
//        });

        edtType.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String[] mucDoCongViec = {"Khó","Bình Thường","Dễ"};
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity2.this);
                builder.setTitle("Chon Muc Do Cong Viec");
                builder.setItems(mucDoCongViec, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        edtType.setText(mucDoCongViec[which]);
                    }
                });
                AlertDialog alertDialog = builder.create();
                alertDialog.show();
            }
        });




    }


//    void getListBook(){
//        list.clear();
//        db.collection("ToDoList")
//                .get()
//                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
//                    @Override
//                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
//                        if (task.isSuccessful()) {
//                            for (QueryDocumentSnapshot document : task.getResult()) {
//                                Log.d(TAG, document.getId() + " => " + document.getData());
//                                Log.d(TAG, "onComplete: " + document.toString());
//                                SparseBooleanArrayKt book = document.toObject(Book.class);
//                                Log.d(TAG, "onComplete: objbook" + book.name + "===" + book.price );
//                                list.add(book);
//                            }
//                            // add xong thi update list view
//                            UpdateListView();
//
//
//                        } else {
//                            Log.w(TAG, "Error getting documents.", task.getException());
//                        }
//
//
//                    }
//                });
//
//
//
//
//        // return listBook;
//
//
//    }

    private void ListenFirebaseFirestore() {
        db.collection("ToDoList")
                .addSnapshotListener(new EventListener<QuerySnapshot>() {
                    @Override
                    public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                        if (error != null) {
                            Toast.makeText(MainActivity2.this, "Error listening for changes: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                            return;
                        }

                        for (DocumentChange dc : value.getDocumentChanges()) {
                            switch (dc.getType()) {
                                case ADDED:
                                    list.add(dc.getDocument().toObject(ToDo.class));
                                    break;
                                case MODIFIED:
                                    ToDo updatedKhoaHoc = dc.getDocument().toObject(ToDo.class);
                                    for (int i = 0; i < list.size(); i++) {
                                        if (list.get(i).getId().equals(updatedKhoaHoc.getId())) {
                                            list.set(i, updatedKhoaHoc);
                                            break;
                                        }
                                    }
                                    break;
                                case REMOVED:
                                    ToDo removedKhoaHoc = dc.getDocument().toObject(ToDo.class);
                                    for (int i = 0; i < list.size(); i++) {
                                        if (list.get(i).getId().equals(removedKhoaHoc.getId())) {
                                            list.remove(i);
                                            break;
                                        }
                                    }
                                    break;
                            }
                        }
                        adapter.notifyDataSetChanged();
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