package com.example.cursuri;

import android.content.ContentUris;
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

public class ListaCursuriActivity extends AppCompatActivity {

    List<Cursuri> cursuri=new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_cursuri);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent it=getIntent();
        cursuri=it.getParcelableArrayListExtra("cursuri");
        ListView lv=findViewById(R.id.listaCursuri);
        ArrayAdapter<Cursuri> adapter=new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,cursuri);
        lv.setAdapter(adapter);
        lv.setOnItemClickListener(((parent, view, position, id) -> {
            Cursuri curs=cursuri.get(position);
            CursDataBase.getInstance(this).cursDao().insert(curs);
            Toast.makeText(this,"A fost inserat in baza de date",Toast.LENGTH_SHORT).show();
        }));
    }
}