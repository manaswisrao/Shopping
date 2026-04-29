package com.example.shopping;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.*;

public class HomeActivity extends AppCompatActivity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_home);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        ListView listView = findViewById(R.id.listView);

        List<Product> list = new ArrayList<>();

        list.add(new Product("Shirt", R.drawable.shirt, 500));
        list.add(new Product("Shoes", R.drawable.shoes, 1200));
        list.add(new Product("Watch", R.drawable.watch, 800));
        list.add(new Product("Phone", R.drawable.phone, 15000));

        listView.setAdapter(new ProductAdapter(this, list));

        findViewById(R.id.btnCart).setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));
    }

    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
}