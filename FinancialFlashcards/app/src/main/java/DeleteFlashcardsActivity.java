package com.example.financialliteracy;

import android.app.AlertDialog;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class DeleteFlashcardsActivity extends AppCompatActivity {

    private DBHelper dbHelper;
    private final ArrayList<String> cards = new ArrayList<>();
    private final ArrayList<Integer> cardIds = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_flashcards);
        dbHelper = new DBHelper(this);
        ListView list = findViewById(R.id.listFlashcards);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, cards);
        list.setAdapter(adapter);
        list.setOnItemClickListener((parent, view, position, id) ->
                confirmDelete(cardIds.get(position)));
        loadCards();
    }

    private void loadCards() {
        cards.clear();
        cardIds.clear();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("flashcards", null, null, null, null, null, "id ASC");
        while (cursor.moveToNext()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
            cardIds.add(id);
            cards.add("ID " + id + " — " + cursor.getString(cursor.getColumnIndexOrThrow("title")));
        }
        cursor.close();
        adapter.notifyDataSetChanged();
    }

    private void confirmDelete(int cardId) {
        new AlertDialog.Builder(this)
                .setTitle("Delete card " + cardId + "?")
                .setMessage("This cannot be undone.")
                .setPositiveButton("Delete", (d, w) -> {
                    SQLiteDatabase db = dbHelper.getWritableDatabase();
                    db.delete("flashcards", "id = ?", new String[]{String.valueOf(cardId)});
                    loadCards();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}