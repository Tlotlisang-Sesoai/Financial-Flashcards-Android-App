package com.example.financialliteracy;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddFlashcardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_flashcard);
        EditText editTitle = findViewById(R.id.editTitle);
        EditText editContent = findViewById(R.id.editContent);
        Button btnSave = findViewById(R.id.btnSave);
        DBHelper dbHelper = new DBHelper(this);
        btnSave.setOnClickListener(v -> {
            String title = editTitle.getText().toString().trim();
            String content = editContent.getText().toString().trim();
            if (title.isEmpty() || content.isEmpty()) {
                Toast.makeText(this, "Question and answer cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }
            ContentValues values = new ContentValues();
            values.put("title", title);
            values.put("content", content);
            SQLiteDatabase db = dbHelper.getWritableDatabase();
            long id = db.insert("flashcards", null, values);
            if (id != -1) {
                Toast.makeText(this, "Flashcard saved", Toast.LENGTH_SHORT).show();
                editTitle.setText("");
                editContent.setText("");
            } else {
                Toast.makeText(this, "Save failed", Toast.LENGTH_SHORT).show();
            }
        });
    }
}