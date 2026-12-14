package com.example.bazededate;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddRestaurantActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_restaurant);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Spinner sp=findViewById(R.id.TipBucatarieSp);
        String[] tip={"Romaneasca","Italiana","Asiatica"};
        ArrayAdapter<String> adapter=new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,tip);
        sp.setAdapter(adapter);
        EditText numeET=findViewById(R.id.numeET);
        RadioGroup nivelPretRG=findViewById(R.id.NivelPretRG);
        CheckBox areTerasaCB=findViewById(R.id.AreTerasaCB);
        Switch acceptaRezervariSW=findViewById(R.id.AcceptaReservariSW);
        RatingBar ratingR=findViewById(R.id.RatingBar);
        Button btn=findViewById(R.id.SalveazaBtn);

        btn.setOnClickListener(v->{
            String nume=numeET.getText().toString();
            String tipBucatarie=sp.getSelectedItem().toString();
            int idRb=nivelPretRG.getCheckedRadioButtonId();
            RadioButton rb=findViewById(idRb);
            String nivelPret=rb.getText().toString();
            boolean areTerasa=areTerasaCB.isChecked();
            boolean acceptaRezervari=acceptaRezervariSW.isChecked();
            float rating=ratingR.getRating();

            Restaurant r=new Restaurant(nume,tipBucatarie,nivelPret,areTerasa,acceptaRezervari,rating);
            long idNou=RestauratDatabase.getInstance(this).restaurantDao().insert(r);
            r.setId((int) idNou);

            Intent it=new Intent();
            Bundle bd=new Bundle();
            bd.putParcelable("restaurant",r);
            it.putExtras(bd);
            setResult(RESULT_OK,it);
            finish();
        });

    }

}