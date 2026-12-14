package com.example.bazededate;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class ListaRestauranteActivity extends AppCompatActivity {

    private List<Restaurant> restaurante=new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_restaurante);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

//        Intent it=getIntent();
//        restaurante=it.getParcelableArrayListExtra("restaurante");

        restaurante=RestauratDatabase.getInstance(this).restaurantDao().getRestaurante();

        ListView lv=findViewById(R.id.listaView);
        RestaurantAdapter adapter=new RestaurantAdapter(getApplicationContext(),restaurante,R.layout.item_restaurant);
        lv.setAdapter(adapter);

        lv.setOnItemLongClickListener(((parent, view, position, id) ->
        {
            Restaurant r=restaurante.get(position);
            RestauratDatabase.getInstance(this).restaurantDao().delete(r);
            restaurante.remove(position);
            adapter.notifyDataSetChanged();
            return true;
        }));
        lv.setOnItemClickListener(((parent, view, position, id) -> {
            Restaurant r=restaurante.get(position);
            r.setAcceptaRezervari(!r.acceptaRezervari);
            RestauratDatabase.getInstance(this).restaurantDao().update(r);
            adapter.notifyDataSetChanged();
        }));
    }
}