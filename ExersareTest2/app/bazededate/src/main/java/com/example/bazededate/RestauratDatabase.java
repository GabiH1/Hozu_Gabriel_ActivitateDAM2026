package com.example.bazededate;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Restaurant.class}, version = 1)
public abstract class RestauratDatabase extends RoomDatabase {
    private static RestauratDatabase instance;
    public abstract RestaurantDao restaurantDao();

    public static synchronized RestauratDatabase getInstance(Context context){
        if(instance==null){
            instance= Room.databaseBuilder(
                    context.getApplicationContext(),
                    RestauratDatabase.class,
                    "restaurante.db")
                    .allowMainThreadQueries().build();
        }
        return instance;
    }

}
