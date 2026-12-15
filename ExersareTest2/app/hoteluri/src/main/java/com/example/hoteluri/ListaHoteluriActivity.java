package com.example.hoteluri;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class ListaHoteluriActivity extends AppCompatActivity {

    List<Hotel> hoteluri=new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_hoteluri);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Intent it=getIntent();
        hoteluri=it.getParcelableArrayListExtra("hoteluri");
        ListView lv=findViewById(R.id.listaHoteluri);
        ArrayAdapter<Hotel> adapter=new ArrayAdapter<>(getApplication(), android.R.layout.simple_list_item_1,hoteluri);
        lv.setAdapter(adapter);

        lv.setOnItemClickListener(((parent, view, position, id) -> {
            Hotel hotel=hoteluri.get(position);
            HotelDatabase.getInstance(this).hotelDao().insert(hotel);
        }));
    }
}