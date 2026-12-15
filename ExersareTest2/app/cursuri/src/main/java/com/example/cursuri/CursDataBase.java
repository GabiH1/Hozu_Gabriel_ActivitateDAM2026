package com.example.cursuri;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
@Database(entities = {Cursuri.class},version = 1)
public abstract class CursDataBase extends RoomDatabase {
    public static CursDataBase instance;
    public abstract CursDao cursDao();
    public static synchronized CursDataBase getInstance(Context ctx)
    {
        if(instance==null)
        {
            instance= Room.databaseBuilder(
                    ctx.getApplicationContext(),
                    CursDataBase.class,
                    "cursuri.db"
            ).allowMainThreadQueries().build();
        }
        return instance;
    }
}
