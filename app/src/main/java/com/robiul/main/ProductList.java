package com.robiul.main;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.robiul.main.config.ApiClient;
import com.robiul.main.config.ProductApiService;
import com.robiul.main.entity.ProductAdapter;
import com.robiul.main.entity.ProductCustome;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductList extends AppCompatActivity {

    RecyclerView recyclerView;
    ProductAdapter adapter;
    ProductApiService productApiService;

    Button fab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_list);

        fab = findViewById(R.id.fabAddProduct);

        recyclerView = findViewById(R.id.recyclerViewProducts);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        productApiService = ApiClient.getClient().create(ProductApiService.class);

        fetchProductsFromApi();
    }

    private void fetchProductsFromApi() {
        Call<List<ProductCustome>> call = productApiService.getAllProducts();

        call.enqueue(new Callback<List<ProductCustome>>() {
            @Override
            public void onResponse(Call<List<ProductCustome>> call, Response<List<ProductCustome>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<ProductCustome> productList = response.body();

                    adapter = new ProductAdapter(productList);
                    recyclerView.setAdapter(adapter);

                } else {
                    Toast.makeText(ProductList.this, "No products found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<ProductCustome>> call, Throwable t) {
                Toast.makeText(ProductList.this, "API Error: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}