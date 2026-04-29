package com.example.shopping;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.*;
import android.widget.*;
import java.util.List;

public class ProductAdapter extends BaseAdapter {

    Context context;
    List<Product> list;

    public ProductAdapter(Context context, List<Product> list) {
        this.context = context;
        this.list = list;
    }

    public int getCount() { return list.size(); }
    public Object getItem(int i) { return list.get(i); }
    public long getItemId(int i) { return i; }

    public View getView(int i, View view, ViewGroup parent) {

        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.product_item, parent, false);
        }

        ImageView img = view.findViewById(R.id.productImage);
        TextView name = view.findViewById(R.id.productName);
        TextView price = view.findViewById(R.id.productPrice);
        Button add = view.findViewById(R.id.btnAdd);

        Product p = list.get(i);

        img.setImageResource(p.image);
        name.setText(p.name);
        price.setText("₹" + p.price);

        add.setOnClickListener(v -> {
            SharedPreferences sp = context.getSharedPreferences("cart", Context.MODE_PRIVATE);
            String cart = sp.getString("items", "");

            cart += p.name + "," + p.image + "," + p.price + "|";
            sp.edit().putString("items", cart).apply();

            Toast.makeText(context, "Added", Toast.LENGTH_SHORT).show();
        });

        return view;
    }
}