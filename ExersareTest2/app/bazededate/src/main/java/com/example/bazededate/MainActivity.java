package com.example.bazededate;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    List<Restaurant> restaurante = new ArrayList<>();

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
        Button bt = findViewById(R.id.button);
        bt.setOnClickListener(v -> {
            Intent it = new Intent(this, AddRestaurantActivity.class);
            startActivityForResult(it, 10);
        });
        Button btn2=findViewById(R.id.button2);
        btn2.setOnClickListener(v->{
            Intent it=new Intent(this, ListaRestauranteActivity.class);
//            Bundle bundle =new Bundle();
//            bundle.putParcelableArrayList("restaurante", (ArrayList<? extends Parcelable>) restaurante);
//            it.putExtras(bundle);
            startActivityForResult(it,20);
        });
        Button btn3=findViewById(R.id.button3);
        btn3.setOnClickListener(v->{
            EditText et=findViewById(R.id.editTextText);
            Float rating=Float.parseFloat(et.getText().toString());
            List<Restaurant> rest=RestauratDatabase.getInstance(this).restaurantDao().getByRatingMinim(rating);
            Toast.makeText(this,rest.toString(),Toast.LENGTH_LONG).show();
        }
    );
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && requestCode == 10) {
            Bundle bd=data.getExtras();
            Restaurant r=bd.getParcelable("restaurant");
            restaurante.add(r);
            Toast.makeText(this,restaurante.toString(),Toast.LENGTH_SHORT).show();
        }
    }
}