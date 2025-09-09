package com.example.lab1_final;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.lab1_final.Adapter.ToDoAdapter;
import com.example.lab1_final.DAO.ToDoDao;
import com.example.lab1_final.DTO.ToDo;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MainActivity extends AppCompatActivity {

    ListView lsToDo;
    ToDoDao toDoDao;
    ToDoAdapter adapter;
    ArrayList<ToDo> list;
    String TAG = "zzzzzzzzzz";
    ToDo CrurrentToDo = null;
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
        lsToDo = findViewById(R.id.lsToDo);
        toDoDao = new ToDoDao(this);
        list = toDoDao.getList();
        adapter = new ToDoAdapter(this,list);
        lsToDo.setAdapter(adapter);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = edtTitle.getText().toString();
                String content = edtContent.getText().toString();
                String date = edtDate.getText().toString();
                String type = edtType.getText().toString();
                if(title.length() <= 3 || content.length() <= 3  || type.length() <= 2 ){
                    Toast.makeText(MainActivity.this,
                            "Tên cân nhập ít nhất 3 ký tu va Type ít nhất 2 kí tự", Toast.LENGTH_SHORT).show();
                    return; // thoat khoi hàm
                }
                if(!isValidDate(edtDate.getText().toString())){
                    Toast.makeText(MainActivity.this, "Định dạng ngày tháng năm không phù hợp", Toast.LENGTH_SHORT).show();
                    return;
                }
                ToDo toDo = new ToDo();
                toDo.setTitle(title);
                toDo.setContent(content);
                toDo.setDate(date);
                toDo.setType(type);

                int res = toDoDao.AddRow(toDo);
                if(res > 0){
                    list.clear();
                    list.addAll(toDoDao.getList());
                    adapter.notifyDataSetChanged();
                    Toast.makeText(MainActivity.this, "Them thanh cong", Toast.LENGTH_SHORT).show();
                }else{
                    Toast.makeText(MainActivity.this,
                            "Lỗi thêm, hãy kiểm tra trùng lặp...", Toast.LENGTH_SHORT).show();
                }
            }
        });

        //sự kiện chọn phần tử
        lsToDo.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                Log.d(TAG, "onItemLongClick: i = " + position + ", l = " + id);

                CrurrentToDo = list.get(position);
                edtTitle.setText(CrurrentToDo.getTitle());
                edtContent.setText(CrurrentToDo.getContent());
                edtDate.setText(CrurrentToDo.getDate());
                edtType.setText(CrurrentToDo.getType());
                return true;
            }
        });

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = edtTitle.getText().toString();
                String content = edtContent.getText().toString();
                String date = edtDate.getText().toString();
                String type = edtType.getText().toString();
                if(title.length() < 3 || content.length() < 3  || type.length() < 2){
                    Toast.makeText(MainActivity.this,
                            "Tên cân nhập ít nhất 3 ký tu va Type ít nhất 2 kí tự", Toast.LENGTH_SHORT).show();
                    return; // thoat khoi hàm
                }
                if(!isValidDate(edtDate.getText().toString())){
                    Toast.makeText(MainActivity.this, "Định dạng ngày tháng năm không phù hợp", Toast.LENGTH_SHORT).show();
                    return;
                }
                //gan
                CrurrentToDo.setTitle(title);
                CrurrentToDo.setContent(content);
                CrurrentToDo.setDate(date);
                CrurrentToDo.setType(type);
                boolean res = toDoDao.updateRow(CrurrentToDo);

                if(res){
                    list.clear();
                    list.addAll(toDoDao.getList());
                    adapter.notifyDataSetChanged();
                    Toast.makeText(MainActivity.this, "Thanh cong", Toast.LENGTH_SHORT).show();
                    CrurrentToDo = null;
                    edtTitle.setText("");
                    edtContent.setText("");
                    edtDate.setText("");
                    edtType.setText("");
                }else{
                    Toast.makeText(MainActivity.this,
                            "Lỗi không sửa được, có thể trùng dữ liệu...", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(CrurrentToDo != null){
                    boolean res = toDoDao.deleteRow(CrurrentToDo);
                    if(res){
                        list.clear();
                        list.addAll( toDoDao.getList());
                        adapter.notifyDataSetChanged();
                        CrurrentToDo = null;// xóa dữ liệu tạm
                        edtTitle.setText("");
                        edtContent.setText("");
                        edtDate.setText("");
                        edtType.setText("");
                    }else{
                        Toast.makeText(MainActivity.this, "Lỗi xóa", Toast.LENGTH_SHORT).show();
                    }

                }else{
                    Toast.makeText(MainActivity.this,
                            "Bấm giữ dòng để chọn bản ghi cần xóa", Toast.LENGTH_SHORT).show();
                }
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