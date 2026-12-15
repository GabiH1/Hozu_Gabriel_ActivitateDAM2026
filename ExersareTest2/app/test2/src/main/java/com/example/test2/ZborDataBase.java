package com.example.test2;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Zbor.class},version = 1)
public abstract class ZborDataBase extends RoomDatabase {
    public static ZborDataBase instance;
    public abstract ZborDao zborDao();
    public static synchronized ZborDataBase getInstance(Context ctx){
        if(instance==null)
        {
            instance= Room.databaseBuilder(
                    ctx.getApplicationContext(),
                    ZborDataBase.class,
                    "zboruri.db"
            ).allowMainThreadQueries().build();
        }
        return instance;
    }
}
