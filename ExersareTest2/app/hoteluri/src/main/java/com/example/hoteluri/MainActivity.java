package com.example.hoteluri;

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

    List<Hotel> hoteluri=new ArrayList<>();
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
            Executor executor= Executors.newSingleThreadExecutor();
            Handler handler=new Handler(Looper.myLooper());
            String link="https://gist.githubusercontent.com/GabiH1/b2ac1a7da932d9dcfbd331230ee90a76/raw";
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
                        while((linie=reader.readLine())!=null)
                        {
                            builder.append(linie);
                        }
                        JSONObject objHote=new JSONObject(builder.toString());
                        JSONArray result=objHote.getJSONArray("hoteluri");
                        List<Hotel> temp=new ArrayList<>();
                        for(int i=0;i<result.length();i++)
                        {
                            JSONObject obj=result.getJSONObject(i);
                            int id=Integer.parseInt(obj.getString("id"));
                            String nume=obj.getString("nume");
                            float pretNoapte=Float.parseFloat(obj.getString("pretNoapte"));
                            boolean areMicDejun=obj.getBoolean("areMicDejun");
                            JSONObject locatie=obj.getJSONObject("locatie");
                            String oras=locatie.getString("oras");
                            int stele=Integer.parseInt(locatie.getString("stele"));

                            temp.add(new Hotel(id,nume,pretNoapte,areMicDejun,oras,stele));
                        }

                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                hoteluri.clear();
                                hoteluri.addAll(temp);
                                Toast.makeText(getApplicationContext(),String.valueOf(hoteluri.size()),Toast.LENGTH_SHORT).show();
                            }
                        });
                    } catch (MalformedURLException e) {
                        throw new RuntimeException(e);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        });
        Button btn2=findViewById(R.id.button2);
        btn2.setOnClickListener(v->{
            Intent it=new Intent(this, ListaHoteluriActivity.class);
            Bundle bundle=new Bundle();
            bundle.putParcelableArrayList("hoteluri",(ArrayList<Hotel>)hoteluri);
            it.putExtras(bundle);
            startActivity(it);
        });
        Button btn3=findViewById(R.id.button3);
        btn3.setOnClickListener(v->{
            Intent it=new Intent(this, ListaDatabase.class);
            startActivity(it);
        });
    }
}