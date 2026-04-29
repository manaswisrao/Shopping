package com.example.shopping;

import android.content.*;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.*;

public class CartActivity extends AppCompatActivity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_cart);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        ListView listView = findViewById(R.id.cartList);

        SharedPreferences sp = getSharedPreferences("cart", MODE_PRIVATE);
        String data = sp.getString("items", "");

        List<Product> list = new ArrayList<>();

        if (!data.isEmpty()) {
            String[] items = data.split("\\|");

            for (String item : items) {
                if (item.isEmpty()) continue;

                String[] parts = item.split(",");

                list.add(new Product(
                        parts[0],
                        Integer.parseInt(parts[1]),
                        Integer.parseInt(parts[2])
                ));
            }
        }

        listView.setAdapter(new ProductAdapter(this, list));

        findViewById(R.id.btnClear).setOnClickListener(v -> {
            sp.edit().clear().apply();
            recreate();
        });

        findViewById(R.id.btnOrder).setOnClickListener(v ->
                Toast.makeText(this, "Order Placed", Toast.LENGTH_SHORT).show());
    }

    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
}