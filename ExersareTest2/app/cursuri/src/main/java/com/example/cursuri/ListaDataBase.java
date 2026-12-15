package com.example.cursuri;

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

public class ListaDataBase extends AppCompatActivity {

    List<Cursuri> cursuri=new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_data_base);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        cursuri=CursDataBase.getInstance(this).cursDao().getCursuri();
        ListView lv=findViewById(R.id.listaBazaDate);
        ArrayAdapter<Cursuri> adapter=new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,cursuri);
        lv.setAdapter(adapter);

        Button btn=findViewById(R.id.butonSelect);
        btn.setOnClickListener(v->{
            EditText et=findViewById(R.id.editText);
            String nume=et.getText().toString();
            List<Cursuri> temp=CursDataBase.getInstance(this).cursDao().getCUrsuriByProfesor(nume);
            cursuri.clear();
            cursuri.addAll(temp);
            adapter.notifyDataSetChanged();
        });
    }
}