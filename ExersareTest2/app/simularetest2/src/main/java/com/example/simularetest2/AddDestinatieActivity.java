package com.example.simularetest2;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddDestinatieActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_destinatie);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        EditText orasET=findViewById(R.id.hozu_gabriel_orasET);
        Spinner categorieSP=findViewById(R.id.hozu_gabriel_categorieSP);
        String[] categorii={"Mare","Munte","City break"};
        ArrayAdapter adapter=new ArrayAdapter(getApplicationContext(), android.R.layout.simple_spinner_item,categorii);
        categorieSP.setAdapter(adapter);
        Switch esteVizitataSW=findViewById(R.id.hozu_gabriel_esteVizitataSW);
        RatingBar ratingRB=findViewById(R.id.hozu_gabriel_ratingRB);
        TextView pretTV=findViewById(R.id.hozu_gabriel_pretET);
        Button btn1=findViewById(R.id.hozu_gabriel_btnSalveaza);

        btn1.setOnClickListener(v->{
            String oras=orasET.getText().toString();
            String categorie=categorieSP.getSelectedItem().toString();
            boolean esteVizitata=esteVizitataSW.isChecked();
            float rating=ratingRB.getRating();
            float pret=Float.parseFloat(pretTV.getText().toString());

            Destinatie d=new Destinatie(oras,categorie,esteVizitata,rating,pret);
            long id=DestinatieDatabase.getInstance(this).destinatieDao().insert(d);
            d.setId((int) id);
            Toast.makeText(this,"Salvat in DB",Toast.LENGTH_SHORT).show();

            finish();
        });
    }
}