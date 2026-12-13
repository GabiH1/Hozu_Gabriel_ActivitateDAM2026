package com.example.exersare2;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Map;

public class FavoriteActivity extends AppCompatActivity {

    private ArrayAdapter<String> adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_favorite);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ListView lvFavorite = findViewById(R.id.lvFavorite);

        SharedPreferences sp;
        sp = getSharedPreferences("favoriteHangare", MODE_PRIVATE);
        int nr = sp.getInt("nr", 0);

        ArrayList<String> listaFavorite = new ArrayList<>();
        for (int i = 0; i < nr; i++) {
            String textHangar = sp.getString("hangar_" + i, "");
            listaFavorite.add(textHangar);
        }

        adapter = new ArrayAdapter<String>(
                this,
                android.R.layout.simple_list_item_1,
                listaFavorite
        );
        lvFavorite.setAdapter(adapter);
    }
}