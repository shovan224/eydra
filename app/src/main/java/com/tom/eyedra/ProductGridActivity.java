package com.tom.eyedra;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.badge.BadgeUtils;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Objects;

public class ProductGridActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TextView txtCategory;
    private MaterialButton btnToggleView, btnSort;
    private ArrayList<Product> productList;
    private ProductAdapter adapter;

    private boolean isGridView = true;
    private boolean sortAscending = true;

    private int cartCount = 0;
    private int favCount = 0;

    private LinearLayout searchContainer;
    private EditText searchBar;

    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_grid);

        initToolbar();
        initViews();

        String category = getIntent().getStringExtra("CATEGORY");
        if (category != null) {
            txtCategory.setText(category);
        } else {
            txtCategory.setText("All Products");
        }

        productList = loadProductsByCategory(category);
        restoreViewPreference();
        setupRecyclerView();
        setupAdapter();

        btnToggleView.setOnClickListener(v -> toggleViewMode());
        btnSort.setOnClickListener(v -> sortProducts());

        if (searchBar != null) {
            searchBar.addTextChangedListener(new TextWatcher() {
                @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
                @Override public void afterTextChanged(Editable s) {}
                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    if (adapter != null) {
                        adapter.getFilter().filter(s);
                    }
                }
            });
        }
    }

    private void initToolbar() {
        toolbar = findViewById(R.id.topAppBar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            getSupportActionBar().setTitle("");
        }
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recyclerViewProducts);
        txtCategory = findViewById(R.id.txtCategory);
        btnToggleView = findViewById(R.id.btnToggleView);
        btnSort = findViewById(R.id.btnSort);
        searchContainer = findViewById(R.id.search_container);
        searchBar = findViewById(R.id.search_bar);
    }

    private void setupAdapter() {
        adapter = new ProductAdapter(this, productList, new ProductAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Product product) {
                Intent intent = new Intent(ProductGridActivity.this, ProductDetailActivity.class);
                intent.putExtra("name", product.getName());
                intent.putExtra("description", product.getDescription());
                intent.putExtra("price", product.getPrice());
                intent.putExtra("imageResId", product.getImageResId());
                startActivity(intent);
            }

            @Override
            public void onAddToCartClick(Product product) {
                cartCount++;
                showBadge(R.id.action_cart, cartCount);
            }

            @Override
            public void onFavoriteClick(Product product) {
                favCount++;
                showBadge(R.id.action_favorite, favCount);
            }
        });
        recyclerView.setAdapter(adapter);
    }

    private ArrayList<Product> loadProductsByCategory(String category) {
        ArrayList<Product> list = new ArrayList<>();
        if ("Sunglasses".equals(category)) {
            list.add(new Product("Sunglass 1", "UV Protection", 1200, R.drawable.sunglass1));
            list.add(new Product("Sunglass 2", "Trendy Look", 1400, R.drawable.sunglass2));
            list.add(new Product("Sunglass 3", "Polarized", 1800, R.drawable.sunglass3));
            list.add(new Product("Sunglass 4", "Classic Black", 2000, R.drawable.sunglass4));
            list.add(new Product("Sunglass 5", "Sporty Design", 2200, R.drawable.sunglass5));
            list.add(new Product("Sunglass 6", "New Arrival", 2500, R.drawable.sunglass6));
            list.add(new Product("Sunglass 7", "Stylish Frame", 2700, R.drawable.sunglass7));
            list.add(new Product("Sunglass 8", "Retro Style", 3000, R.drawable.sunglass8));
            list.add(new Product("Sunglass 9", "Premium Quality", 3500, R.drawable.sunglass9));
            list.add(new Product("Sunglass 10", "Best Seller", 3800, R.drawable.sunglass10));
        } else if ("Eyeglasses".equals(category)) {
            list.add(new Product("Eyeglass 1", "Classic Design", 1000, R.drawable.eyeglass1));
            list.add(new Product("Eyeglass 2", "Trendy Frame", 1200, R.drawable.eyeglass2));
            list.add(new Product("Eyeglass 3", "Lightweight", 1500, R.drawable.eyeglass3));
            list.add(new Product("Eyeglass 4", "Stylish Look", 1700, R.drawable.eyeglass4));
            list.add(new Product("Eyeglass 5", "Premium Quality", 2000, R.drawable.eyeglass5));
            list.add(new Product("Eyeglass 6", "Durable Frame", 2200, R.drawable.eyeglass6));
            list.add(new Product("Eyeglass 7", "Fashionable", 2500, R.drawable.eyeglass7));
            list.add(new Product("Eyeglass 8", "New Collection", 2800, R.drawable.eyeglass8));
            list.add(new Product("Eyeglass 9", "Modern Style", 3000, R.drawable.eyeglass9));
            list.add(new Product("Eyeglass 10", "Best Seller", 3500, R.drawable.eyeglass10));
        }
        return list;
    }

    private void setupRecyclerView() {
        if (isGridView) {
            recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
            btnToggleView.setIcon(ContextCompat.getDrawable(this, R.drawable.ic_grid));
        } else {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            btnToggleView.setIcon(ContextCompat.getDrawable(this, R.drawable.ic_list));
        }
    }

    private void toggleViewMode() {
        isGridView = !isGridView;
        setupRecyclerView();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        SharedPreferences prefs = getSharedPreferences("ViewPrefs", MODE_PRIVATE);
        prefs.edit().putBoolean("isGridView", isGridView).apply();
    }

    private void restoreViewPreference() {
        SharedPreferences prefs = getSharedPreferences("ViewPrefs", MODE_PRIVATE);
        isGridView = prefs.getBoolean("isGridView", true);
    }

    private void sortProducts() {
        if (productList == null || productList.isEmpty() || adapter == null) return;
        if (sortAscending) {
            Collections.sort(productList, Comparator.comparingInt(Product::getPrice));
        } else {
            Collections.sort(productList, (p1, p2) -> Integer.compare(p2.getPrice(), p1.getPrice()));
        }
        sortAscending = !sortAscending;
        adapter.updateList(productList);
        if (searchBar != null && !searchBar.getText().toString().trim().isEmpty()) {
            searchBar.setText("");
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.top_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            onBackPressed();
            return true;
        } else if (id == R.id.action_search) {
            toggleSearchBar();
            return true;
        } else if (id == R.id.action_favorite) {
            return true;
        } else if (id == R.id.action_cart) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void toggleSearchBar() {
        if (searchContainer != null) {
            if (searchContainer.getVisibility() == View.GONE) {
                searchContainer.setVisibility(View.VISIBLE);
                if (searchBar != null) {
                    searchBar.requestFocus();
                }
            } else {
                searchContainer.setVisibility(View.GONE);
                if (searchBar != null) {
                    searchBar.setText("");
                    searchBar.clearFocus();
                }
            }
        }
    }

    private void showBadge(int menuItemId, int count) {
        try {
            BadgeDrawable badge = BadgeDrawable.create(this);
            badge.setNumber(count);
            badge.setBackgroundColor(ContextCompat.getColor(this, R.color.purple_500));
            BadgeUtils.attachBadgeDrawable(badge, toolbar, menuItemId);
        } catch (Exception e) {
        }
    }
}
