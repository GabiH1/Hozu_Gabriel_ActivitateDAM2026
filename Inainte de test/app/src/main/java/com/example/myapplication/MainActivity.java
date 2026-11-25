package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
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

    List<Tableta> tablete=new ArrayList<>();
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
    }

    public void AdaugaTableta(View view) {
        Intent intent = new Intent(this, AddTabletaActivity.class);
        startActivityForResult(intent, 10);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode==10 && resultCode==RESULT_OK)
        {
            Bundle b=data.getExtras();
            Tableta t=b.getParcelable("tableta");
            tablete.add(t);
            Toast.makeText(this, "Tableta adaugata cu succes", Toast.LENGTH_SHORT).show();
        }
    }

    public void ListaTablete(View view) {
        Intent intent=new Intent(this,ListaTableteActivity.class);
        Bundle b=new Bundle();
        b.putParcelableArrayList("tablete", (ArrayList<? extends Parcelable>) tablete);
        intent.putExtras(b);
        startActivityForResult(intent,20);
    }
}