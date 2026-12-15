package com.example.cursuri;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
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
List<Cursuri> cursuri=new ArrayList<>();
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
            String link="https://pdm.ase.ro/cursuri.json";
            executor.execute(new Runnable() {
                @Override
                public void run() {
                    HttpsURLConnection con=null;
                    try{
                        URL url=new URL(link);
                        con= (HttpsURLConnection) url.openConnection();
                        InputStream is=con.getInputStream();
                        BufferedReader reader=new BufferedReader(new InputStreamReader(is));
                        StringBuilder buider=new StringBuilder();
                        String linie;
                        while((linie=reader.readLine())!=null)
                        {
                            buider.append(linie);
                        }
                        JSONObject objCurs=new JSONObject(buider.toString());
                        JSONArray rezultat=objCurs.getJSONArray("cursuri");
                        List<Cursuri> listaTemp=new ArrayList<>();
                        for(int i=0;i<rezultat.length();i++)
                        {
                            JSONObject obiect=rezultat.getJSONObject(i);
                            int id=Integer.parseInt(obiect.getString("idCurs"));
                            String denumire=obiect.getString("denumire");
                            String profesorTitular=obiect.getString("profesorTitular");
                            listaTemp.add(new Cursuri(id,denumire,profesorTitular));
                        }

                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                cursuri.clear();
                                cursuri.addAll(listaTemp);
                                Toast.makeText(getApplicationContext(),
                                        String.valueOf(cursuri.size()),Toast.LENGTH_SHORT).show();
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
            Intent it=new Intent(this, ListaCursuriActivity.class);
            Bundle bundle=new Bundle();
            bundle.putParcelableArrayList("cursuri",(ArrayList<Cursuri>)cursuri);
            it.putExtras(bundle);
            startActivity(it);
        });
        Button btn3=findViewById(R.id.button3);
        btn3.setOnClickListener(v->{
            Intent it=new Intent(getApplicationContext(), ListaDataBase.class);
            startActivity(it);
        });
    }

}