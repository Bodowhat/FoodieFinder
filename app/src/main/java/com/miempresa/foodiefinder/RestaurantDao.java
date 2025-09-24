package com.miempresa.foodiefinder;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface RestaurantDao {
    @Insert
    void insert(Restaurant restaurant);

    @Query("SELECT * FROM restaurant_table")
    List<Restaurant> getAllRestaurants();
}