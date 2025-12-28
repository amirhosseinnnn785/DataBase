package com.example.database; 

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editName, editAge;
    Button btnAdd, btnShow;
    TextView textResult;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        db = openOrCreateDatabase("MyDB", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS users(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, age INTEGER)");

        editName = findViewById(R.id.editName);
        editAge = findViewById(R.id.editAge);
        btnAdd = findViewById(R.id.btnAdd);
        btnShow = findViewById(R.id.btnShow);
        textResult = findViewById(R.id.textResult);

        btnAdd.setOnClickListener(v -> {
            String name = editName.getText().toString().trim();
            String ageText = editAge.getText().toString().trim();

            if (name.isEmpty() || ageText.isEmpty()) {
                Toast.makeText(this, "نام و سن رو پر کن!", Toast.LENGTH_SHORT).show();
                return;
            }

            int age = Integer.parseInt(ageText);

            ContentValues values = new ContentValues();
            values.put("name", name);
            values.put("age", age);

            db.insert("users", null, values);

            Toast.makeText(this, "اضافه شد!", Toast.LENGTH_SHORT).show();
            editName.setText("");
            editAge.setText("");
            showAll();
        });

        btnShow.setOnClickListener(v -> showAll());
    }

    private void showAll() {
        Cursor c = db.rawQuery("SELECT * FROM users", null);
        StringBuilder result = new StringBuilder();

        if (c.moveToFirst()) {
            do {
                int id = c.getInt(0);
                String name = c.getString(1);
                int age = c.getInt(2);
                result.append("شماره: ").append(id)
                        .append(" → ").append(name)
                        .append(" (").append(age).append(" ساله)\n\n");
            } while (c.moveToNext());
        } else {
            result.append("هنوز کسی اضافه نشده!");
        }

        textResult.setText(result.toString());
        c.close();
    }

    @Override
    protected void onDestroy() {
        db.close();
        super.onDestroy();
    }
}