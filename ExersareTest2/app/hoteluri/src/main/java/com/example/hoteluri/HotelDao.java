package com.example.hoteluri;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface HotelDao {
    @Insert
    void insert(Hotel hotel);
    @Query("select * from hotel")
    List<Hotel> getHoteluri();
    @Query("select * from hotel where stele>=:stele")
    List<Hotel> getHoteluriByStele(int stele);
}
