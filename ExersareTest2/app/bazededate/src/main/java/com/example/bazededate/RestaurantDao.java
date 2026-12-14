package com.example.bazededate;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface RestaurantDao {
    @Insert
    long insert(Restaurant restaurant);


    @Query("SELECT * FROM restaurante")
    List<Restaurant> getRestaurante();

    @Query("select * from restaurante where rating>=:ratingMinim")
    List<Restaurant> getByRatingMinim(float ratingMinim);

    @Update
    void update(Restaurant restaurant);

    @Delete
    void delete(Restaurant restaurant);
}
