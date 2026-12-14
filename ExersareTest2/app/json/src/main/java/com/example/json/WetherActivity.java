package com.example.json;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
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
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import javax.net.ssl.HttpsURLConnection;

public class WetherActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_wether);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText editText = findViewById(R.id.editText);
        Spinner spinner = findViewById(R.id.ZileSp);
        Button button = findViewById(R.id.button);
        TextView textView = findViewById(R.id.textView);

        String[] optiuni = {"1 zi", "5 zile"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, optiuni);
        spinner.setAdapter(adapter);

        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.myLooper());

        button.setOnClickListener(v -> {
            String orasCautat = editText.getText().toString();
            String alegereZile = spinner.getSelectedItem().toString();


            textView.setText("Se incarca prognoza");

            executor.execute(new Runnable() {
                @Override
                public void run() {
                    HttpURLConnection con1 = null;
                    HttpURLConnection con2 = null;
                    try {
                        String orasEncoded = URLEncoder.encode(orasCautat, "UTF-8");
                        String linkOras = "https://geocoding-api.open-meteo.com/v1/search?name="
                                + orasEncoded + "&count=1";
                        URL url1 = new URL(linkOras);
                        con1 = (HttpsURLConnection) url1.openConnection();
                        InputStream is1 = con1.getInputStream();
                        BufferedReader reader1 = new BufferedReader(new InputStreamReader(is1));
                        StringBuilder builder1 = new StringBuilder();
                        String linie1;
                        while ((linie1 = reader1.readLine()) != null) {
                            builder1.append(linie1);
                        }
                        reader1.close();
                        JSONObject objOras = new JSONObject(builder1.toString());
                        if (!objOras.has("results")) {
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    textView.setText("Orasul nu a fost gasit.");
                                }
                            });
                            return;
                        }

                        JSONArray results = objOras.getJSONArray("results");
                        if (results.length() == 0) {
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    textView.setText("Orasul nu a fost gasit.");
                                }
                            });
                            return;
                        }

                        JSONObject primulOras = results.getJSONObject(0);
                        final double lat = primulOras.getDouble("latitude");
                        final double lon = primulOras.getDouble("longitude");
                        final String numeGasit = primulOras.optString("name", orasCautat);

                        // Toast pe firul principal (verificare intermediara)
                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(
                                        WetherActivity.this,
                                        "Gasit: " + numeGasit + " (" + lat + ", " + lon + ")",
                                        Toast.LENGTH_SHORT
                                ).show();
                            }
                        });

                        // 2. Al doilea request: prognoza pe 1 zi sau 5 zile
                        int nrZile = 1;
                        if ("5 zile".equals(alegereZile)) {
                            nrZile = 5;
                        }

                        String linkVreme = "https://api.open-meteo.com/v1/forecast"
                                + "?latitude=" + lat
                                + "&longitude=" + lon
                                + "&daily=temperature_2m_max,temperature_2m_min"
                                + "&forecast_days=" + nrZile
                                + "&timezone=auto";

                        URL url2 = new URL(linkVreme);
                        con2 = (HttpURLConnection) url2.openConnection();
                        InputStream is2 = con2.getInputStream();
                        BufferedReader reader2 = new BufferedReader(new InputStreamReader(is2));
                        StringBuilder builder2 = new StringBuilder();
                        String linie2;
                        while ((linie2 = reader2.readLine()) != null) {
                            builder2.append(linie2);
                        }
                        reader2.close();

                        JSONObject objVreme = new JSONObject(builder2.toString());
                        JSONObject daily = objVreme.getJSONObject("daily");

                        JSONArray zile = daily.getJSONArray("time");
                        JSONArray minime = daily.getJSONArray("temperature_2m_min");
                        JSONArray maxime = daily.getJSONArray("temperature_2m_max");

                        StringBuilder rezultat = new StringBuilder();
                        rezultat.append("Oras: ").append(numeGasit).append("\n\n");

                        for (int i = 0; i < zile.length(); i++) {
                            String data = zile.getString(i);
                            double tMin = minime.getDouble(i);
                            double tMax = maxime.getDouble(i);

                            rezultat.append("Ziua ").append(i + 1)
                                    .append(" (").append(data).append("):\n")
                                    .append("Min: ").append(tMin).append(" °C, ")
                                    .append("Max: ").append(tMax).append(" °C\n\n");
                        }

                        final String textFinal = rezultat.toString();
                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                textView.setText(textFinal);
                            }
                        });
                    } catch (UnsupportedEncodingException e) {
                        throw new RuntimeException(e);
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
    }
}