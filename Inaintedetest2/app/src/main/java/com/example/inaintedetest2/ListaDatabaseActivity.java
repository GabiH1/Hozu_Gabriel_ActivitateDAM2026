package com.example.inaintedetest2;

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

public class ListaDatabaseActivity extends AppCompatActivity {

    List<Masina> masini=new ArrayList<>();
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
        masini=MasinaDatabase.getInstance(this).masinaDao().getMasini();
        ListView lv=findViewById(R.id.listaData);
        ArrayAdapter<Masina> adapter=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,masini);
        lv.setAdapter(adapter);

        Button btn=findViewById(R.id.btnSortare);
        btn.setOnClickListener(v->{
            EditText et=findViewById(R.id.pretET);
            float pret=Float.parseFloat(et.getText().toString());
            List<Masina> temp=MasinaDatabase.getInstance(this).masinaDao().getMasiniByPret(pret);
            masini.clear();
            masini.addAll(temp);
            adapter.notifyDataSetChanged();
        });

        lv.setOnItemClickListener(((parent, view, position, id) -> {
            Masina masina=masini.get(position);
            masina.setPret((float) (masina.getPret()*1.25));
            MasinaDatabase.getInstance(this).masinaDao().update(masina);
            adapter.notifyDataSetChanged();
        }));

        lv.setOnItemLongClickListener(((parent, view, position, id) -> {
            Masina masina=masini.get(position);
            masini.remove(position);
            MasinaDatabase.getInstance(this).masinaDao().delete(masina);
            adapter.notifyDataSetChanged();
            return true;
        }));
    }
}