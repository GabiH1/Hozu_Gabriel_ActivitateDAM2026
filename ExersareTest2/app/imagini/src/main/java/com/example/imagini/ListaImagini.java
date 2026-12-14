package com.example.imagini;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.renderscript.ScriptGroup;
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
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import javax.net.ssl.HttpsURLConnection;

public class ListaImagini extends AppCompatActivity {

    List<Imagini> lista=new ArrayList<>();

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

        List<String> linkuriImagini = new ArrayList<>();
        linkuriImagini.add("https://www.animalhumanesociety.org/sites/default/files/styles/crop_16_9_960x540/public/media/image/2026-06/dsc02722.jpg");
        linkuriImagini.add("https://cdn.theatlantic.com/thumbor/vDZCdxF7pRXmZIc5vpB4pFrWHKs=/559x0:2259x1700/1080x1080/media/img/mt/2017/06/shutterstock_319985324/original.jpg");
        linkuriImagini.add("https://wpcdn.web.wsu.edu/news/uploads/sites/2797/2025/03/cat2-1024x676.jpg");
        linkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/2/25/Siam_lilacpoint.jpg");
        linkuriImagini.add("https://thumb.wikimedia.org/wikipedia/commons/thumb/6/68/Orange_tabby_cat_sitting_on_fallen_leaves-Hisashi-01A.jpg/250px-Orange_tabby_cat_sitting_on_fallen_leaves-Hisashi-01A.jpg");

        Executor executor= Executors.newSingleThreadExecutor();
        Handler handler=new Handler(Looper.myLooper());
        List<Bitmap> imagini=new ArrayList<>();
        executor.execute(new Runnable() {
            @Override
            public void run() {
                for (String link : linkuriImagini) {
                    HttpsURLConnection con=null;
                    try {
                        URL url = new URL(link);
                        con= (HttpsURLConnection) url.openConnection();
                        InputStream is=con.getInputStream();
                        imagini.add(BitmapFactory.decodeStream(is));
                    } catch (MalformedURLException e) {
                        throw new RuntimeException(e);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        lista=new ArrayList<>();
                        lista.add(new Imagini("Pisica1",imagini.get(0),"https://www.animalhumanesociety.org/sites/default/files/styles/crop_16_9_960x540/public/media/image/2026-06/dsc02722.jpg"));
                        lista.add(new Imagini("Pisica2",imagini.get(1),"https://cdn.theatlantic.com/thumbor/vDZCdxF7pRXmZIc5vpB4pFrWHKs=/559x0:2259x1700/1080x1080/media/img/mt/2017/06/shutterstock_319985324/original.jpg"));
                        lista.add(new Imagini("Pisica3",imagini.get(2),"https://wpcdn.web.wsu.edu/news/uploads/sites/2797/2025/03/cat2-1024x676.jpg"));
                        lista.add(new Imagini("Pisica4",imagini.get(3),"https://upload.wikimedia.org/wikipedia/commons/2/25/Siam_lilacpoint.jpg"));
                        lista.add(new Imagini("Pisica5",imagini.get(4),"https://thumb.wikimedia.org/wikipedia/commons/thumb/6/68/Orange_tabby_cat_sitting_on_fallen_leaves-Hisashi-01A.jpg/250px-Orange_tabby_cat_sitting_on_fallen_leaves-Hisashi-01A.jpg"));

                        ListView lv=findViewById(R.id.imaginiLV);
                        ImageAdapter adapter=new ImageAdapter(getApplicationContext(),R.layout.items_imagini,lista);
                        lv.setAdapter(adapter);


                        lv.setOnItemClickListener((parent, view, position, id) -> {
                            Intent it = new Intent(getApplicationContext(), WebViewActivity.class);
                            it.putExtra("link", lista.get(position).getLink());
                            startActivity(it);
                        });
                    }
                });

            }
        });

    }
}