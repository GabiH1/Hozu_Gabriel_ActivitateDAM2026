package com.example.inaintedetest2;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface MasinaDao {
    @Insert
    void insert(Masina masina);
    @Query("select * from masina")
    List<Masina> getMasini();
    @Query("select * from masina where pret<=:pret")
    List<Masina> getMasiniByPret(float pret);
    @Update
    void update(Masina masina);
    @Delete
    void delete(Masina masina);
}
