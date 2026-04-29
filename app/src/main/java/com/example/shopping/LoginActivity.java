package com.example.shopping;

import android.content.*;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText username, password;

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_login);

        username = findViewById(R.id.username);
        password = findViewById(R.id.password);

        Button login = findViewById(R.id.loginBtn);
        TextView register = findViewById(R.id.registerLink);

        login.setOnClickListener(v -> {

            SharedPreferences sp = getSharedPreferences("user", MODE_PRIVATE);

            String u = sp.getString("username", "");
            String p = sp.getString("password", "");

            if (username.getText().toString().equals(u)
                    && password.getText().toString().equals(p)) {

                Intent i = new Intent(this, HomeActivity.class);
                i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(i);

            } else {
                Toast.makeText(this, "Invalid Login", Toast.LENGTH_SHORT).show();
            }
        });

        register.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }
}