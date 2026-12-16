package com.example.inaintedetest2;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Masina.class},version = 1)
public abstract class MasinaDatabase extends RoomDatabase {
    public static MasinaDatabase instance;
    public abstract MasinaDao masinaDao();
    public static synchronized MasinaDatabase getInstance(Context ctx){
        if(instance==null)
        {
            instance= Room.databaseBuilder(
                    ctx.getApplicationContext(),
                    MasinaDatabase.class,
                    "masini.db"
            ).allowMainThreadQueries().build();
        }
        return instance;
    }
}
