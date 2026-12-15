package com.example.test2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class ListaZboruriActivity extends AppCompatActivity {
    List<Zbor> zboruri=new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_zboruri);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent it=getIntent();
        zboruri=it.getParcelableArrayListExtra("zboruri");
        ListView lv=findViewById(R.id.hozu_gabriel_listView);
        ArrayAdapter<Zbor> adapter=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,zboruri);
        lv.setAdapter(adapter);

        lv.setOnItemClickListener(((parent, view, position, id) -> {
            Zbor zbor=zboruri.get(position);
            ZborDataBase.getInstance(this).zborDao().insert(zbor);
            Toast.makeText(this,"S-a inserat in baza de date",Toast.LENGTH_SHORT).show();
        }));
    }
}