package com.example.simularetest2;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import javax.net.ssl.HttpsURLConnection;

public class ListaImaginiActivity extends AppCompatActivity {

    List<Imagine> lista = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_imagini);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        List<String> lunkuriImagini = new ArrayList<>();
        lunkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/5/5e/Tour_Eiffel_-_25_Janvier_2012_-_Paris,_FRANCE.JPG");
        lunkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/7/7a/Colosseum_in_rome.jpg");
        lunkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/thumb/8/85/Oia%2C_Santorini.jpg/1280px-Oia%2C_Santorini.jpg");
        lunkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/thumb/0/06/Bran_castle_courtyard_round_tower.jpg/960px-Bran_castle_courtyard_round_tower.jpg");
        lunkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/thumb/5/58/Tokyo_Tower_2023.jpg/960px-Tokyo_Tower_2023.jpg");

        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.myLooper());
        List<Bitmap> imagini = new ArrayList<>();
        executor.execute(new Runnable() {
            @Override
            public void run() {
                for (String link : lunkuriImagini) {
                    HttpsURLConnection con = null;
                    try {
                        URL url = new URL(link);
                        con = (HttpsURLConnection) url.openConnection();
//                        con.setRequestProperty("User-Agent", "Mozilla/5.0");
                        InputStream is = con.getInputStream();
                        imagini.add(BitmapFactory.decodeStream(is));
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        lista = new ArrayList<>();
                        lista.add(new Imagine("Paris", imagini.get(0), "https://ro.wikipedia.org/wiki/Paris"));
                        lista.add(new Imagine("Roma", imagini.get(1), "https://ro.wikipedia.org/wiki/Roma"));
                        lista.add(new Imagine("Santorini", imagini.get(2), "https://ro.wikipedia.org/wiki/Santorini"));
                        lista.add(new Imagine("Brasov", imagini.get(3), "https://ro.wikipedia.org/wiki/Bra%C8%99ov"));
                        lista.add(new Imagine("Tokyo", imagini.get(4), "https://ro.wikipedia.org/wiki/Tokyo"));

                        ListView lv = findViewById(R.id.hozu_gabriel_listaImagini);
                        ImagineAdapter adapter = new ImagineAdapter(getApplicationContext(), lista, R.layout.item_imagine);
                        lv.setAdapter(adapter);

                        lv.setOnItemClickListener(((parent, view, position, id) -> {
                            Intent it=new Intent(getApplicationContext(), WebViewActivity.class);
                            it.putExtra("link",lista.get(position).getLink());
                            startActivity(it);
                        }));
                    }
                });
            }
        });
    }
}