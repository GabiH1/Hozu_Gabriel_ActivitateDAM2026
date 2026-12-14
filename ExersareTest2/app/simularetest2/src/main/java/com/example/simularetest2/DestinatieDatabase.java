package com.example.simularetest2;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Destinatie.class},version = 1)
public abstract class DestinatieDatabase extends RoomDatabase {
    private static DestinatieDatabase instance;
    public abstract DestinatieDao destinatieDao();
    public static synchronized DestinatieDatabase getInstance(Context context)
    {
        if(instance==null)
        {
            instance= Room.databaseBuilder(
                    context,
                    DestinatieDatabase.class,
                    "destinatii.db")
                    .allowMainThreadQueries().build();
        }
        return instance;
    }
}
