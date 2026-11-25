package com.example.exersare2;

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
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ImaginiActivity extends AppCompatActivity {

    List<String> linkuriImagini = new ArrayList<>();
    List<ImaginiHangare> lista = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_imagini);

        linkuriImagini.add("https://img.magnific.com/premium-photo/spacious-aircraft-hangar-with-bright-lighting-clean-surface_908344-151517.jpg");
        linkuriImagini.add("https://plus.unsplash.com/premium_photo-1661963747336-44ac33c19145?fm=jpg");
        linkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/2/21/Hangar.jpeg");
        linkuriImagini.add("https://images.unsplash.com/photo-1571406172996-99dcf29b2f7a?fm=jpg");
        linkuriImagini.add("https://img.magnific.com/premium-photo/displaying-3d-miniature-airport-hangar-white-background_847439-91663.jpg");

        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        List<Bitmap> imagini = new ArrayList<>();
        executor.execute(new Runnable() {
            @Override
            public void run() {
                for (String link : linkuriImagini) {
                    HttpURLConnection con = null;
                    try {
                        URL url = new URL(link);
                        con = (HttpURLConnection) url.openConnection();
                        InputStream is = con.getInputStream();
                        Bitmap bmp = BitmapFactory.decodeStream(is);
                        if (bmp != null) {
                            imagini.add(bmp);
                        }
                        is.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    } finally {
                        if (con != null) {
                            con.disconnect();
                        }
                    }
                }

                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        lista = new ArrayList<>();
                        String[] titluri = {"Hangar Avioane Mari", "Hangar Elicoptere", "Hangar Wikipedia", "Hangar Modern", "Hangar Aeroport"};
                        String[] webLinks = {
                                "https://en.wikipedia.org/wiki/Hangar",
                                "https://ro.wikipedia.org/wiki/Hangar",
                                "https://commons.wikimedia.org/wiki/Category:Aircraft_hangars",
                                "https://www.britannica.com/technology/hangar",
                                "https://en.wiktionary.org/wiki/hangar"
                        };

                        for (int i = 0; i < imagini.size(); i++) {
                            lista.add(new ImaginiHangare(titluri[i % titluri.length], imagini.get(i), webLinks[i % webLinks.length]));
                        }

                        ListView lv = findViewById(R.id.imagini);
                        ImagineAdapter adapter = new ImagineAdapter(getApplicationContext(), R.layout.items_imagini, lista);
                        lv.setAdapter(adapter);

                        lv.setOnItemClickListener((parent, view, position, id) -> {
                            ImaginiHangare item = lista.get(position);
                            android.content.Intent intent = new android.content.Intent(ImaginiActivity.this, WebViewActivity.class);
                            intent.putExtra("link", item.getLink());
                            startActivity(intent);
                        });
                    }
                });
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

}