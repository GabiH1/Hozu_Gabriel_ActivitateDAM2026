package com.example.simularetest2;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class ListaDestinatiiActivity extends AppCompatActivity {
List<Destinatie> destinatii=new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_destinatii);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        destinatii=DestinatieDatabase.getInstance(this).destinatieDao().getRestaurante();
        ListView lv=findViewById(R.id.hozu_gabriel_lista);
        DestinatieAdapter adapter=new DestinatieAdapter(getApplicationContext(),destinatii,R.layout.item_destinatie);
        lv.setAdapter(adapter);

        lv.setOnItemClickListener(((parent, view, position, id) -> {
            Destinatie destinatie=destinatii.get(position);
            destinatie.setEsteVizate(!destinatie.isEsteVizate());
            DestinatieDatabase.getInstance(this).destinatieDao().update(destinatie);
            adapter.notifyDataSetChanged();
        }));
        lv.setOnItemLongClickListener(((parent, view, position, id) -> {
            Destinatie destinatie=destinatii.get(position);
            DestinatieDatabase.getInstance(this).destinatieDao().delete(destinatie);
            destinatii.remove(position);
            adapter.notifyDataSetChanged();
            return true;
        }));
    }
}