package com.example.cursuri;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface CursDao {
    @Insert
    void insert(Cursuri curs);
    @Query("select * from cursuri")
    List<Cursuri> getCursuri();
    @Query("select * from cursuri where profesorTitular=:profesor")
    List<Cursuri> getCUrsuriByProfesor(String profesor);
}
