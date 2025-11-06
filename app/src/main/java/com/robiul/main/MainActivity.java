package com.robiul.main;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.robiul.main.config.ApiClient;
import com.robiul.main.config.ProductApiService;
import com.robiul.main.entity.ProductCustome;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private ProductApiService productApiService;

    Button product;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        productApiService = ApiClient.getClient().create(ProductApiService.class);

//        loadProducts();
//
//        addNewProduct();

        // Button init
        product = findViewById(R.id.productbtn); // ✅ activity_main.xml-এ থাকা আইডি

        product.setOnClickListener(v-> {
            Intent intent = new Intent(MainActivity.this, ProductList.class);
            startActivity(intent);
        });


//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
    }

//    private void loadProducts() {
//        productApiService.getAllProducts().enqueue(new Callback<List<ProductCustome>>() {
//            @Override
//            public void onResponse(Call<List<ProductCustome>> call, Response<List<ProductCustome>> response) {
//                if (response.isSuccessful() && response.body() != null) {
//                    for (ProductCustome product : response.body()) {
//                        Log.d("PRODUCT", "Name: " + product.getName() + ", Price: " + product.getPrice());
//                    }
//                } else {
//                    Toast.makeText(MainActivity.this, "Failed to fetch products ❌", Toast.LENGTH_SHORT).show();
//                }
//            }
//
//            @Override
//            public void onFailure(Call<List<ProductCustome>> call, Throwable t) {
//                Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
//            }
//        });
//    }
//
//    private void addNewProduct() {
//        ProductCustome newProduct = new ProductCustome();
//        newProduct.setName("Laptop");
//        newProduct.setDescription("High-end gaming laptop");
//        newProduct.setPrice(1200.0f);
//        newProduct.setQuantity(5);
//        newProduct.setCategory("Electronics");
//        newProduct.setBrand("ASUS");
//        newProduct.setActive(true);
//
//        productApiService.addProduct(newProduct).enqueue(new Callback<ProductCustome>() {
//            @Override
//            public void onResponse(Call<ProductCustome> call, Response<ProductCustome> response) {
//                if (response.isSuccessful()) {
//                    Toast.makeText(MainActivity.this, "Product Added ✅", Toast.LENGTH_SHORT).show();
//                } else {
//                    Toast.makeText(MainActivity.this, "Failed to Add Product ❌", Toast.LENGTH_SHORT).show();
//                }
//            }
//
//            @Override
//            public void onFailure(Call<ProductCustome> call, Throwable t) {
//                Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
//            }
//        });
//    }
}