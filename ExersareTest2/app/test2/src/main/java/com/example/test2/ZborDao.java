package com.example.test2;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ZborDao {
    @Insert
    void insert(Zbor zbor);
    @Query("select * from zboruri")
    List<Zbor> getZboruri();
    @Query("select * from zboruri where destinatie=:destinatie")
    List<Zbor> getByDestinatie(String destinatie);
    @Update
    void update(Zbor zbor);
    @Delete
    void delete(Zbor zbor);
}
