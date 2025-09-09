package com.example.lab7bbbb;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

public class MainActivity extends AppCompatActivity {
    FirebaseFirestore db;
    RecyclerView rcv;
    KhoaHocAdapter adapter;
    ArrayList<KhoaHocDTO> list;
    EditText edt_Title, edt_content, edt_date, edt_type;
    Button btnadd;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Handling system window insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize Firebase Firestore
        db = FirebaseFirestore.getInstance();

        // Initialize views
        rcv = findViewById(R.id.rcv);
        edt_Title = findViewById(R.id.edt_Title);
        edt_content = findViewById(R.id.edt_content);
        edt_date = findViewById(R.id.edt_date);
        edt_type = findViewById(R.id.edt_type);
        btnadd = findViewById(R.id.btnadd);

        // Initialize list and adapter
        list = new ArrayList<>();
        adapter = new KhoaHocAdapter(this, list);

        // Setup RecyclerView
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        rcv.setLayoutManager(linearLayoutManager);
        rcv.setAdapter(adapter);

        // Listen for changes in Firestore
        ListenFirebaseFirestore();

        // Set click listener for btnadd
        btnadd.setOnClickListener(v -> {
            String title = edt_Title.getText().toString();
            String content = edt_content.getText().toString();
            String date = edt_date.getText().toString();
            String type = edt_type.getText().toString();
            if (title.isEmpty() || content.isEmpty() || date.isEmpty() || type.isEmpty()) {
                Toast.makeText(MainActivity.this, "Ban can nhap du thong tin", Toast.LENGTH_SHORT).show();
                return;
            }
            SimpleDateFormat sp = new SimpleDateFormat("dd/MM/yyyy");
            try {
                sp.parse(date);
            } catch (Exception e) {
                Toast.makeText(MainActivity.this, "Ngay khong hop le", Toast.LENGTH_SHORT).show();
                return;
            }

            String id = UUID.randomUUID().toString();
            KhoaHocDTO khoaHoc = new KhoaHocDTO(id, title, content, date, type, 0);
            HashMap<String, Object> hashMap = khoaHoc.convertHashMap();

            // Save to Firestore
            db.collection("ToDoList").document(id)
                    .set(hashMap)
                    .addOnSuccessListener(aVoid -> {
                        Toast.makeText(MainActivity.this, "Data added successfully!", Toast.LENGTH_SHORT).show();
                        // Optionally, clear the input fields
                        edt_Title.setText("");
                        edt_content.setText("");
                        edt_date.setText("");
                        edt_type.setText("");
                    })
                    .addOnFailureListener(e -> Toast.makeText(MainActivity.this, "Error adding data: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        });
    }

    private void ListenFirebaseFirestore() {
        db.collection("ToDoList")
                .addSnapshotListener(new EventListener<QuerySnapshot>() {
                    @Override
                    public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                        if (error != null) {
                            Toast.makeText(MainActivity.this, "Error listening for changes: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                            return;
                        }

                        for (DocumentChange dc : value.getDocumentChanges()) {
                            KhoaHocDTO khoaHoc = dc.getDocument().toObject(KhoaHocDTO.class);
                            switch (dc.getType()) {
                                case ADDED:
                                    list.add(khoaHoc);
                                    break;
                                case MODIFIED:
                                    updateKhoaHoc(khoaHoc);
                                    break;
                                case REMOVED:
                                    removeKhoaHoc(khoaHoc);
                                    break;
                            }
                        }
                        adapter.notifyDataSetChanged();
                    }
                });
    }

    private void updateKhoaHoc(KhoaHocDTO updatedKhoaHoc) {
        for (int i = 0; i < list.size(); i++) {
            if (updatedKhoaHoc.getId() != null && updatedKhoaHoc.getId().equals(list.get(i).getId())) {
                list.set(i, updatedKhoaHoc);
                break;
            }
        }
    }

    private void removeKhoaHoc(KhoaHocDTO removedKhoaHoc) {
        for (int i = 0; i < list.size(); i++) {
            if (removedKhoaHoc.getId() != null && removedKhoaHoc.getId().equals(list.get(i).getId())) {
                list.remove(i);
                break;
            }
        }
    }
}
