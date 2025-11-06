package com.robiul.main.config;

import com.robiul.main.entity.ProductCustome;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ProductApiService {
    @GET("products")
    Call<List<ProductCustome>> getAllProducts();

    @POST("products")
    Call<ProductCustome> addProduct(@Body ProductCustome product);
}
