package com.example.test2;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class ListaBazeDateActivity extends AppCompatActivity {
    List<Zbor> zboruriBazeDate=new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_baze_date);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        zboruriBazeDate=ZborDataBase.getInstance(this).zborDao().getZboruri();
        ListView lv=findViewById(R.id.hozu_gabriel_listaBazeDate);
        ArrayAdapter<Zbor> adapter=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,zboruriBazeDate);
        lv.setAdapter(adapter);

        Button btn=findViewById(R.id.buton);
        btn.setOnClickListener(v->{
            EditText et=findViewById(R.id.editText);
            String destinatie=et.getText().toString();
            List<Zbor> filtrate;
            filtrate=ZborDataBase.getInstance(this).zborDao().getByDestinatie(destinatie);
            zboruriBazeDate.clear();
            zboruriBazeDate.addAll(filtrate);
            adapter.notifyDataSetChanged();
        });
    }
}