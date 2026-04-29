package com.example.shopping;

import android.content.*;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_register);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        EditText u = findViewById(R.id.username);
        EditText e = findViewById(R.id.email);
        EditText p = findViewById(R.id.password);

        Button btn = findViewById(R.id.registerBtn);

        btn.setOnClickListener(v -> {

            if (u.getText().toString().isEmpty() ||
                    e.getText().toString().isEmpty() ||
                    p.getText().toString().isEmpty()) {

                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences sp = getSharedPreferences("user", MODE_PRIVATE);

            sp.edit()
                    .putString("username", u.getText().toString())
                    .putString("password", p.getText().toString())
                    .apply();

            Toast.makeText(this, "Registered", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
}