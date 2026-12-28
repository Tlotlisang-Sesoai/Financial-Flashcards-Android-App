package com.example.financialliteracy;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class UpdateFlashcardsActivity extends AppCompatActivity {

    private DBHelper dbHelper;
    private EditText editId, editTitle, editContent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_flashcards);
        dbHelper = new DBHelper(this);
        editId = findViewById(R.id.editId);
        editTitle = findViewById(R.id.editTitle);
        editContent = findViewById(R.id.editContent);
        Button btnLoad = findViewById(R.id.btnLoad);
        Button btnSave = findViewById(R.id.btnSave);

        int id = getIntent().getIntExtra("card_id", -1);
        if (id != -1) {
            editId.setText(String.valueOf(id));
            loadCard(id);
        }
        btnLoad.setOnClickListener(v -> {
            try {
                loadCard(Integer.parseInt(editId.getText().toString().trim()));
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Enter a valid card ID", Toast.LENGTH_SHORT).show();
            }
        });
        btnSave.setOnClickListener(v -> saveCard());
    }

    private void loadCard(int id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("flashcards", null, "id = ?",
                new String[]{String.valueOf(id)}, null, null, null);
        if (cursor.moveToFirst()) {
            editTitle.setText(cursor.getString(cursor.getColumnIndexOrThrow("title")));
            editContent.setText(cursor.getString(cursor.getColumnIndexOrThrow("content")));
        } else {
            Toast.makeText(this, "No card with ID " + id, Toast.LENGTH_SHORT).show();
        }
        cursor.close();
    }

    private void saveCard() {
        try {
            int id = Integer.parseInt(editId.getText().toString().trim());
            String title = editTitle.getText().toString().trim();
            String content = editContent.getText().toString().trim();
            if (title.isEmpty() || content.isEmpty()) {
                Toast.makeText(this, "Title and content cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }
            ContentValues values = new ContentValues();
            values.put("title", title);
            values.put("content", content);
            int rows = dbHelper.getWritableDatabase()
                    .update("flashcards", values, "id = ?", new String[]{String.valueOf(id)});
            Toast.makeText(this, rows > 0 ? "Card updated" : "No card with ID " + id,
                    Toast.LENGTH_SHORT).show();
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter a valid card ID", Toast.LENGTH_SHORT).show();
        }
    }
}