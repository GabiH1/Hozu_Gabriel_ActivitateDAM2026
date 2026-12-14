package com.example.simularetest2;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import javax.crypto.spec.DESedeKeySpec;

@Dao
public interface DestinatieDao {
    @Insert
    long insert(Destinatie destinatie);
    @Query("select * from destinatii")
    List<Destinatie> getRestaurante();
    @Query("select * from destinatii where oras=:oras")
    List<Destinatie> getRestauranteByNume(String oras);
    @Update
    void update(Destinatie destinatie);
    @Delete
    void delete(Destinatie destinatie);
}
