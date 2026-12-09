package com.example.exersare2;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface HangarDao {
    @Insert
    long insert(Hangar hangar);
    @Query("SELECT * FROM hangare")
    List<Hangar> getHangare();

    @Update
    void update(Hangar hangar);

    @Delete
    void delete(Hangar hangar);

    @Query("SELECT * FROM hangare WHERE nume = :nume")
    List<Hangar> getByNume(String nume);
}
