package com.example.demosqlite_2;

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

import com.example.demosqlite_2.Adapter.CatAdapter;
import com.example.demosqlite_2.DAO.CatDAO;
import com.example.demosqlite_2.DTO.CatDTO;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    CatDAO catDAO;
    String TAG = "zzzzzzzzzzz";
    ArrayList<CatDTO> listCat;
    ListView lvCat;
    Button btnAdd, btnUpdate, btnDelete;
    EditText edCatName,edid;
    CatAdapter adapter ;
    CatDTO objCrurrentCat = null;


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
        catDAO = new CatDAO(this);
// tạo dto
//        CatDTO objCat = new CatDTO();
//        objCat.setName("Xe Máy");
//// ghi vào bảng
//        int id =  catDAO.AddRow( objCat );
//        if(id ==-1){
//            Log.d(TAG, "onCreate: Lỗi không thêm đươc");
//        }else{
//            Log.d(TAG, "onCreate Thêm thành công: id = " + id);
//        }
        listCat = catDAO.getList();// gán dữ liệu sẽ tự khởi tạo giá trị của biến
        if(listCat.size()>0){
            for(int i=0; i<listCat.size();i++){
                CatDTO tmp = listCat.get(i);
                Log.d(TAG, "onCreate: phần tử thứ " + i + ": id = "+
                        tmp.getId() + ",name="+ tmp.getName());
            }
        }else{
            Log.d(TAG, "onCreate: Không có dữ liệu trong danh sách");
        }
        //anh xa
        lvCat = findViewById(R.id.lv_cat);
        btnAdd = findViewById(R.id.btn_add);
        btnUpdate = findViewById(R.id.btn_update);
        btnDelete = findViewById(R.id.btn_delete);
        edCatName = findViewById(R.id.ed_catname);

        catDAO = new CatDAO(this); // Khởi tạo DAO


        resetTable();

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                CatDTO cat = new CatDTO();
//                cat.setName(edCatName.getText().toString());
//                catDAO.AddRow(cat);
//                resetTable();


                // có thể viết tách riêng code này thành hàm riêng
                //1. Lấy dữ liệu người dùng nhập trên edittext
                String catName = edCatName.getText().toString();
                // kiểm tra hợp lệ dữ liệu truowcs khi thêm, VD:
                if(catName.length()<3){
                    Toast.makeText(MainActivity.this,
                            "Tên cân nhập ít nhất 3 ký tu", Toast.LENGTH_SHORT).show();
                    return; // thoat khoi hàm
                }

                CatDTO objCat = new CatDTO();
                objCat.setName( catName );
                //2. Ghi vao CSDL
                int res = catDAO.AddRow(objCat); // ghi vào CSDL
                //3. Cập nhật ds
                if(res>0){ // Ghi thành công
                    listCat.clear(); // xóa hết
                    listCat.addAll(catDAO.getList());
                    adapter.notifyDataSetChanged();
                }else{
                    Toast.makeText(MainActivity.this,
                            "Lỗi thêm, hãy kiểm tra trùng lặp...", Toast.LENGTH_SHORT).show();
                }
            }
        });


        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                CatDTO cat = new CatDTO();
//                cat.setId(Integer.parseInt(edid.getText().toString()));
//                if(catDAO.deleteRow(cat)){
//                    Toast.makeText(MainActivity.this, "Xoa thanh cong", Toast.LENGTH_SHORT).show();
//                    resetTable();
//                }
//                else
//                    Toast.makeText(MainActivity.this, "Xoa khong thanh cong", Toast.LENGTH_SHORT).show();
                if(objCrurrentCat!= null){
                    boolean res = catDAO.deleteRow(objCrurrentCat);
                    if(res){
                        listCat.clear();
                        listCat.addAll( catDAO.getList());
                        adapter.notifyDataSetChanged();
                        objCrurrentCat = null;// xóa dữ liệu tạm
                        edCatName.setText("");
                    }else{
                        Toast.makeText(MainActivity.this, "Lỗi xóa", Toast.LENGTH_SHORT).show();
                    }

                }else{
                    Toast.makeText(MainActivity.this,
                            "Bấm giữ dòng để chọn bản ghi cần xóa", Toast.LENGTH_SHORT).show();
                }

            }
        });

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                CatDTO cat = new CatDTO();
//                cat.setId(Integer.parseInt(edid.getText().toString()));
//                cat.setName(edCatName.getText().toString());
//                if(catDAO.updateRow(cat)){
//                    Toast.makeText(MainActivity.this, "Update thanh cong", Toast.LENGTH_SHORT).show();
//                    resetTable();
//                }
//                else{
//                    Toast.makeText(MainActivity.this, "Update khong thanh cong ", Toast.LENGTH_SHORT).show();
//                }
                //1. Lấy dữ lệu nhập
                String catName = edCatName.getText().toString();
                //2. Validate ....


                //3. Gán dữ liệu vao đối tượng
                objCrurrentCat.setName(catName);
                //4. Ghi vào CSDL
                boolean res = catDAO.updateRow( objCrurrentCat );
                if(res){ // sửa thành cong
                    listCat.clear();
                    listCat.addAll( catDAO.getList());
                    adapter.notifyDataSetChanged();
                    objCrurrentCat = null;// xóa dữ liệu tạm
                    edCatName.setText(""); // xóa trống ô text
                }else{
                    Toast.makeText(MainActivity.this,
                            "Lỗi không sửa được, có thể trùng dữ liệu...", Toast.LENGTH_SHORT).show();
                }


            }
        });

        //sự kiện chọn phần tử
        lvCat.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                Log.d(TAG, "onItemLongClick: i = " + position + ", l = " + id);

                objCrurrentCat = listCat.get(position);
                edCatName.setText(objCrurrentCat.getName());
                return true;
            }
        });


    }
    public void resetTable(){
        // khởi tạo list
        listCat = catDAO.getList();
// khởi tạo Adapter
        adapter = new CatAdapter(this,listCat);
        lvCat.setAdapter( adapter ); // gắn adapter vào listview
    }

}