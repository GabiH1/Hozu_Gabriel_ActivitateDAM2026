package com.example.exersare2;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Hangar.class}, version = 1)
public abstract class HangarDatabase extends RoomDatabase {
    private static HangarDatabase instance;
    public abstract HangarDao hangarDao();
    public static synchronized HangarDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            HangarDatabase.class,
                            "hangare.db")
                    .allowMainThreadQueries()
                    .build();
        }
        return instance;
    }

}
