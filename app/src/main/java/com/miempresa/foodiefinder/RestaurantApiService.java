package com.miempresa.foodie_finder;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface RestaurantApiService {
    @GET("restaurants")
    Call<List<Restaurant>> getRestaurants();
}