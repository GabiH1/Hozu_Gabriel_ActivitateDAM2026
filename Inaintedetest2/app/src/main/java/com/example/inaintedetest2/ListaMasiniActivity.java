package com.example.inaintedetest2;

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

public class ListaMasiniActivity extends AppCompatActivity {

    List<Masina> masini=new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_masini);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Intent it=getIntent();
        masini=it.getParcelableArrayListExtra("masini");
        ListView lv=findViewById(R.id.listaMAsini);
        ArrayAdapter<Masina> adapter=new ArrayAdapter<>(getApplication(), android.R.layout.simple_list_item_1,masini);
        lv.setAdapter(adapter);
        lv.setOnItemClickListener(((parent, view, position, id) -> {
            Masina masina=masini.get(position);
            MasinaDatabase.getInstance(this).masinaDao().insert(masina);
        }));
    }
}