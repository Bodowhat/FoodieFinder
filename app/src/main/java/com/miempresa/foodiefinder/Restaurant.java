package com.miempresa.foodiefinder;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "restaurant_table")
public class Restaurant {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;
    private String address;
    private double rating;

    public Restaurant(String name, String address, double rating) {
        this.name = name;
        this.address = address;
        this.rating = rating;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public double getRating() { return rating; }
}