package com.example.simularetest2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button btn = findViewById(R.id.button);
        btn.setOnClickListener(v -> {
            Intent it = new Intent(this, AddDestinatieActivity.class);
            startActivity(it);
        });

        Button btn2 = findViewById(R.id.button2);
        btn2.setOnClickListener(v -> {
            Intent it = new Intent(this, ListaDestinatiiActivity.class);
            startActivity(it);
        });
        Button btn3 = findViewById(R.id.button3);
        btn3.setOnClickListener(v -> {
            EditText et=findViewById(R.id.editTextText);
            String oras=et.getText().toString();
            List<Destinatie> destinatiiDinOras=DestinatieDatabase.getInstance(this).destinatieDao().getRestauranteByNume(oras);
            TextView tv=findViewById(R.id.textView);
            tv.setText(destinatiiDinOras.toString());
        });
        Button btn4=findViewById(R.id.button4);
        btn4.setOnClickListener(v->{
            Intent it=new Intent(this, ListaImaginiActivity.class);
            startActivity(it);
        });
    }
}