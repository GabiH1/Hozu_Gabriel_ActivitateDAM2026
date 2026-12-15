package com.example.hoteluri;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Hotel.class},version = 1)
public abstract class HotelDatabase extends RoomDatabase {
    public static HotelDatabase instance;
    public abstract HotelDao hotelDao();
    public static synchronized HotelDatabase getInstance(Context ctx)
    {
        if(instance==null)
        {
            instance= Room.databaseBuilder(ctx.getApplicationContext(),HotelDatabase.class,"hoteluri.db").
                    allowMainThreadQueries().build();
        }
        return instance;
    }
}
