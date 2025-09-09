package com.example.demosqlite;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.demosqlite.DAO.CatDAO;
import com.example.demosqlite.Model.CatModel;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    CatDAO catDAO;
    String TAG = "zzzzzzzzzzzzzzzz";
    ArrayList<CatModel> listCat;
    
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
        //----------------------------------------------------------------------\\
        catDAO = new CatDAO(this);// Khởi tạo DAO

        //---DEMO thêm thể loại
//        //tao Model
//        CatModel objCat = new CatModel();
//        objCat.setName("Xe Máy");
//        //ghi vào bảng
//        int id = catDAO.addRow(objCat);
//        if(id == -1){
//            Log.d(TAG, "onCreate: Loi khong them duoc");
//        }
//        else {
//            Log.d(TAG, "onCreate: Them thanh cong " + id);
//        }

        //----------------Demo lấy danh sách
        listCat = catDAO.getList();// gán dữ liệu sẽ tự khởi tạo trong DataBase
        if(listCat.size() > 0){
            for (int i = 0; i < listCat.size();i++){
                CatModel tmp = listCat.get(i);
                Log.d(TAG, "onCreate: Phần tử thứ " + i + ": id = " + tmp.getId() +
                        ", name = " + tmp.getName());
            }
        }else {
            Log.d(TAG, "onCreate: Không có dữ liệu trong danh sách");
        }
    }
}