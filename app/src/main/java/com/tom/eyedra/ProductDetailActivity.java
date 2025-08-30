package com.tom.eyedra;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.button.MaterialButton;

public class ProductDetailActivity extends AppCompatActivity {

    private ImageView imgProduct;
    private TextView txtName, txtDescription, txtPrice;
    private MaterialButton btnAddToCart, btnFavorite;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        initToolbar();
        initViews();

        String name = getIntent().getStringExtra("name");
        String description = getIntent().getStringExtra("description");
        int price = getIntent().getIntExtra("price", 0);
        int imageResId = getIntent().getIntExtra("imageResId", 0);

        txtName.setText(name);
        txtDescription.setText(description);
        txtPrice.setText("₹ " + price);
        if (imageResId != 0) {
            imgProduct.setImageResource(imageResId);
        }

        btnAddToCart.setOnClickListener(v -> {
        });

        btnFavorite.setOnClickListener(v -> {
        });
    }

    private void initToolbar() {
        Toolbar toolbar = findViewById(R.id.topAppBar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            getSupportActionBar().setTitle("");
        }
    }

    private void initViews() {
        imgProduct = findViewById(R.id.imgProduct);
        txtName = findViewById(R.id.txtName);
        txtDescription = findViewById(R.id.txtDesc);
        txtPrice = findViewById(R.id.txtPrice);
        btnAddToCart = findViewById(R.id.btnAddToCart);
        btnFavorite = findViewById(R.id.btnFavorite);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
