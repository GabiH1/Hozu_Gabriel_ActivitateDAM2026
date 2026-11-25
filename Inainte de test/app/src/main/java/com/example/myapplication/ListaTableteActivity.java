package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class ListaTableteActivity extends AppCompatActivity {

    List<Tableta> tablete=new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_tablete);

        Intent it=getIntent();
        Bundle b=it.getExtras();
        tablete=b.getParcelableArrayList("tablete");

        ListView lv=findViewById(R.id.Hozu_Gabriel_listView);
        TabletaAdapter adapter=new TabletaAdapter(tablete,this,R.layout.item_tableta);
        lv.setAdapter(adapter);

        lv.setOnItemClickListener((parent, view, position, id) -> {
            Tableta t=tablete.get(position);
            Toast.makeText(this, t.toString(), Toast.LENGTH_SHORT).show();
        });

        lv.setOnItemLongClickListener((parent, view, position, id) -> {
            Tableta tableta=tablete.get(position);
            tableta.setSpatiuMemorie((int) (tableta.getSpatiuMemorie()*0.9f));
            adapter.notifyDataSetChanged();
            return true;
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}