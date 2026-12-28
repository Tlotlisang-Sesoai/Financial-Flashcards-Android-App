package com.example.financialliteracy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnView = findViewById(R.id.btnView);
        Button btnUpdate = findViewById(R.id.btnUpdate);
        Button btnDelete = findViewById(R.id.btnDelete);
        btnAdd.setOnClickListener(v -> startActivity(new Intent(this, AddFlashcardActivity.class)));
        btnView.setOnClickListener(v -> startActivity(new Intent(this, ViewFlashcardsActivity.class)));
        btnUpdate.setOnClickListener(v -> startActivity(new Intent(this, UpdateFlashcardsActivity.class)));
        btnDelete.setOnClickListener(v -> startActivity(new Intent(this, DeleteFlashcardsActivity.class)));
    }
}