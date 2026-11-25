package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddTabletaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_tableta);

        Spinner spinner=findViewById(R.id.Hozu_Gabriel_modelSp);
        String modele[]={"Asus","Dell","Lenovo","Acer"};
        ArrayAdapter<String> adapter=new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item,modele);
        spinner.setAdapter(adapter);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void SalveazaTableta(View view) {
        TextView idTabletaTv=findViewById(R.id.Hozu_Gabriel_idTableta);
        Spinner modelSp=findViewById(R.id.Hozu_Gabriel_modelSp);
        TextView spatiuMemorieTv=findViewById(R.id.Hozu_Gabriel_spatiuMemorie);
        CheckBox esteOled=findViewById(R.id.Hozu_Gabriel_esteOled);

        int idTableta=Integer.parseInt(idTabletaTv.getText().toString());
        String model=modelSp.getSelectedItem().toString();
        int spatiuMemorie=Integer.parseInt(spatiuMemorieTv.getText().toString());
        boolean esteOled1=esteOled.isChecked();
        Tableta t=new Tableta(idTableta,model,spatiuMemorie,esteOled1);

        Intent it=new Intent();
        Bundle b=new Bundle();
        b.putParcelable("tableta",t);
        it.putExtras(b);
        setResult(RESULT_OK,it);
        finish();
    }

}