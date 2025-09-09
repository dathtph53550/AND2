package com.example.demofirebase;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    FirebaseFirestore db ; ;
    String TAG = "zzzzzzz";
    List<Book> listBook = new ArrayList<>();
    ListView lvBook;
    ArrayAdapter adapterListBook;
    Button btnAdd;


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
        // Tạo danh sách rỗng để hiển thị listview trống, khi nào lấy được dữ liệu sẽ cập nhật hiển thị lên list
        lvBook = findViewById(R.id.lv_book);
        btnAdd = findViewById(R.id.btn_add);


        listBook = new ArrayList<>();
        adapterListBook = new ArrayAdapter(this, android.R.layout.simple_list_item_1, listBook);
        lvBook.setAdapter( adapterListBook );

        FirebaseApp.initializeApp(this);
        db  = FirebaseFirestore.getInstance();


        getListBook();

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AddBook();
            }
        });


    }

    void getListBook(){
        listBook.clear();
        db.collection("books")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                Log.d(TAG, document.getId() + " => " + document.getData());
                                Log.d(TAG, "onComplete:z " + document.toString());
                                Book book = document.toObject(Book.class);
                                Log.d(TAG, "onComplete: objbook" + book.name + "===" + book.price );
                                listBook.add(book);
                            }
                            // add xong thi update list view
                            UpdateListView();


                        } else {
                            Log.w(TAG, "Error getting documents.", task.getException());
                        }
                    }
                });

        // return listBook;
    }

    void UpdateListView(){


        Log.d(TAG, "onCreate: listbook = " + listBook.size());
        adapterListBook.notifyDataSetChanged();
    }

    void AddBook(){
        Book book = new Book();
        book.name = "Truyện Kiều";
        book.author = "Nguyễn Du";
        book.price = 50000;


        db.collection("books")
                .add( book )
                .addOnSuccessListener(new OnSuccessListener<DocumentReference>() {
                    @Override
                    public void onSuccess(DocumentReference documentReference) {
                        Log.d("zzzz", "onSuccess: Thêm sách thành công");
                        getListBook();
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Log.d("zzzz", "onFailure: lỗi thêm sách");
                        e.printStackTrace();
                    }
                });
    }





}