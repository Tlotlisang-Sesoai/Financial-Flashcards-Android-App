package com.example.financialliteracy;

import android.app.AlertDialog;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ViewFlashcardsActivity extends AppCompatActivity {

    private DBHelper dbHelper;
    private final ArrayList<String> cards = new ArrayList<>();
    private final ArrayList<Integer> cardIds = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_flashcards);
        dbHelper = new DBHelper(this);
        ListView list = findViewById(R.id.listFlashcards);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, cards);
        list.setAdapter(adapter);
        list.setOnItemLongClickListener((parent, view, position, id) -> {
            showOptions(cardIds.get(position));
            return true;
        });
        loadCards();
    }

    private void loadCards() {
        cards.clear();
        cardIds.clear();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("flashcards", null, null, null, null, null, "id ASC");
        while (cursor.moveToNext()) {
            cardIds.add(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
            cards.add(cursor.getString(cursor.getColumnIndexOrThrow("title"))
                    + "\n" + cursor.getString(cursor.getColumnIndexOrThrow("content")));
        }
        cursor.close();
        adapter.notifyDataSetChanged();
    }

    private void showOptions(int cardId) {
        new AlertDialog.Builder(this)
                .setTitle("Card " + cardId)
                .setItems(new CharSequence[]{"Update", "Delete"}, (dialog, which) -> {
                    if (which == 0) {
                        startActivity(new Intent(this, UpdateFlashcardsActivity.class)
                                .putExtra("card_id", cardId));
                    } else {
                        SQLiteDatabase db = dbHelper.getWritableDatabase();
                        db.delete("flashcards", "id = ?", new String[]{String.valueOf(cardId)});
                        loadCards();
                    }
                })
                .show();
    }
}