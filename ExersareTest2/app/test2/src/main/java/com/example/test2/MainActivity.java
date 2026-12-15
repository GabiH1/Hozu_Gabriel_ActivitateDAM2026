package com.example.test2;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import javax.net.ssl.HttpsURLConnection;

public class MainActivity extends AppCompatActivity {

    List<Zbor> zboruri=new ArrayList<>();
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

        Button btn1=findViewById(R.id.button);
        btn1.setOnClickListener(v->{
            Executor executor=Executors.newSingleThreadExecutor();
            Handler handler=new Handler(Looper.myLooper());
            String link="https://pdm.ase.ro/zboruri.json";
            executor.execute(new Runnable() {
                @Override
                public void run() {
                    HttpsURLConnection con=null;
                    try{
                        URL url=new URL(link);
                        con= (HttpsURLConnection) url.openConnection();
                        InputStream is=con.getInputStream();
                        BufferedReader reader=new BufferedReader(new InputStreamReader(is));
                        StringBuilder builder=new StringBuilder();
                        String linie;
                        while((linie= reader.readLine())!=null)
                        {
                            builder.append(linie);
                        }
                        JSONObject zbor=new JSONObject(builder.toString());
                        JSONArray rezultat=zbor.getJSONArray("zboruri");
                        List<Zbor> listaTemp=new ArrayList<>();
                        for(int i=0;i<rezultat.length();i++)
                        {
                            JSONObject obj=rezultat.getJSONObject(i);
                            int id=Integer.parseInt(obj.getString("id"));
                            String destinatie=obj.getString("destinatie");
                            int durata=Integer.parseInt(obj.getString("durata"));

                            listaTemp.add(new Zbor(id,destinatie,durata));
                        }

                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                zboruri.clear();
                                zboruri.addAll(listaTemp);
                                Toast.makeText(getApplicationContext(),
                                        String.valueOf(zboruri.size())+getString(R.string.zboruri),Toast.LENGTH_SHORT).show();
                            }
                        });

                    } catch (MalformedURLException e) {
                        e.printStackTrace();
                    } catch (IOException e) {
                        e.printStackTrace();
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            });
        });
        Button btn2=findViewById(R.id.button2);
        btn2.setOnClickListener(v->{
            Intent it=new Intent(getApplicationContext(), ListaZboruriActivity.class);
            Bundle bundle=new Bundle();
            bundle.putParcelableArrayList("zboruri", (ArrayList<Zbor>) zboruri);
            it.putExtras(bundle);
            startActivity(it);
        });
        Button btn3=findViewById(R.id.button3);
        btn3.setOnClickListener(v->{
            Intent it=new Intent(this, ListaBazeDateActivity.class);
            startActivity(it);
        });
    }
}