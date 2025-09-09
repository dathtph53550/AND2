package com.example.lab1_and102;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab1_and102.Adapter.ListToDoAdapter;
import com.example.lab1_and102.DAO.ToDoDao;
import com.example.lab1_and102.DTO.ToDo;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    RecyclerView rcToDo;
    ToDoDao toDoDao;
    ListToDoAdapter adapter;
    ArrayList<ToDo> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //anh xa
        EditText edtTitle = findViewById(R.id.edtTitle);
        EditText edtContent = findViewById(R.id.edtContent);
        EditText edtDate = findViewById(R.id.edtDate);
        EditText edtType = findViewById(R.id.edtType);
        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnUpdate = findViewById(R.id.btnUpdate);
        Button btnDelete = findViewById(R.id.btnDelete);
        rcToDo = findViewById(R.id.rcToDo);
        toDoDao = new ToDoDao(this);
        list = toDoDao.getListTodo();
        adapter = new ListToDoAdapter(this,list);
        rcToDo.setAdapter(adapter);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = edtTitle.getText().toString();
                String content = edtContent.getText().toString();
                String date = edtDate.getText().toString();
                String type = edtType.getText().toString();
                if(title.trim().isEmpty() || content.trim().isEmpty() ||date.trim().isEmpty() || type.trim().isEmpty()){
                    Toast.makeText(MainActivity.this, "Chưa nhập đủ", Toast.LENGTH_SHORT).show();
                    return;
                }
                ToDo toDo = new ToDo();
                toDo.setTitle(title);
                toDo.setContent(content);
                toDo.setDate(date);
                toDo.setType(type);
                toDo.setStatus(1);
                boolean res = toDoDao.addToDo(toDo);
                if(res){
                    list.clear();
                    list.addAll(toDoDao.getListTodo());
                    adapter.notifyDataSetChanged();
                    Toast.makeText(MainActivity.this, "Thanh cong", Toast.LENGTH_SHORT).show();
                }else{
                    Toast.makeText(MainActivity.this,
                            "Lỗi thêm, hãy kiểm tra trùng lặp...", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}