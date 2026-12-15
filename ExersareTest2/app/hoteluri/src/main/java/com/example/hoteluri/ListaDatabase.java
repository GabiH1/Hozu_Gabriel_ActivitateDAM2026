package com.example.hoteluri;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class ListaDatabase extends AppCompatActivity {

    List<Hotel> hoteluri=new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_database);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        hoteluri=HotelDatabase.getInstance(this).hotelDao().getHoteluri();
        ListView lv=findViewById(R.id.listaDatabase);
        ArrayAdapter<Hotel>adapter=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,hoteluri);
        lv.setAdapter(adapter);

        Button btn=findViewById(R.id.filtrarebtn);
        btn.setOnClickListener(v->{
            EditText et=findViewById(R.id.steleET);
            int stele=Integer.parseInt(et.getText().toString());
            List<Hotel> temp=HotelDatabase.getInstance(this).hotelDao().getHoteluriByStele(stele);
            hoteluri.clear();
            hoteluri.addAll(temp);
            adapter.notifyDataSetChanged();
        });
    }
}