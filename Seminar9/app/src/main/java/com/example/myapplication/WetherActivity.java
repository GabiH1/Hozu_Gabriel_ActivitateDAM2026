package com.example.myapplication;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class WetherActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wether);

        EditText editText = findViewById(R.id.editText);
        Spinner spinner = findViewById(R.id.ZileSp);
        Button button = findViewById(R.id.button);
        TextView textView = findViewById(R.id.textView);

        String[] optiuni = {"1 zi", "5 zile"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, optiuni);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        button.setOnClickListener(v -> {
            String orasCautat = editText.getText().toString().trim();
            String alegereZile = spinner.getSelectedItem().toString();

            if (orasCautat.isEmpty()) {
                Toast.makeText(this, "Introduceti un nume de oras!", Toast.LENGTH_SHORT).show();
                return;
            }

            textView.setText("Se incarca prognoza...");

            executor.execute(new Runnable() {
                @Override
                public void run() {
                    String apiKey = "YOUR_API_KEY";
                    String cheieOras = "";

                    try {
                        String cityEncoded = URLEncoder.encode(orasCautat, "UTF-8");
                        String linkCitySearch = "https://dataservice.accuweather.com/locations/v1/cities/search?q=" + cityEncoded + "&apikey=" + apiKey;

                        URL url = new URL(linkCitySearch);
                        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                        conn.setRequestMethod("GET");

                        int responseCode = conn.getResponseCode();
                        if (responseCode != HttpURLConnection.HTTP_OK) {
                            InputStreamReader isr = conn.getErrorStream() != null ? new InputStreamReader(conn.getErrorStream()) : null;
                            String errMsg = "Eroare la cautare oras (HTTP " + responseCode + ")";
                            if (isr != null) {
                                BufferedReader reader = new BufferedReader(isr);
                                StringBuilder errBuilder = new StringBuilder();
                                String line;
                                while ((line = reader.readLine()) != null) {
                                    errBuilder.append(line);
                                }
                                errMsg += ": " + errBuilder.toString();
                            }
                            final String finalErrMsg = errMsg;
                            handler.post(() -> textView.setText(finalErrMsg));
                            return;
                        }

                        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                        StringBuilder builder = new StringBuilder();
                        String linie;
                        while ((linie = reader.readLine()) != null) {
                            builder.append(linie);
                        }

                        JSONArray vector = new JSONArray(builder.toString());
                        if (vector.length() > 0) {
                            JSONObject obiect = vector.getJSONObject(0);
                            cheieOras = obiect.getString("Key");
                        }

                        String cheiaGasita = cheieOras;
                        handler.post(() -> Toast.makeText(WetherActivity.this, "Cheie obtinuta: " + cheiaGasita, Toast.LENGTH_SHORT).show());

                        if (!cheieOras.isEmpty()) {
                            String tipPrognoza = "1day";
                            if ("5 zile".equals(alegereZile)) {
                                tipPrognoza = "5day";
                            }

                            String linkForecast = "https://dataservice.accuweather.com/forecasts/v1/daily/" + tipPrognoza + "/" + cheieOras + "?apikey=" + apiKey + "&metric=true";

                            URL url2 = new URL(linkForecast);
                            HttpURLConnection conn2 = (HttpURLConnection) url2.openConnection();
                            conn2.setRequestMethod("GET");

                            int responseCode2 = conn2.getResponseCode();
                            if (responseCode2 != HttpURLConnection.HTTP_OK) {
                                InputStreamReader isr2 = conn2.getErrorStream() != null ? new InputStreamReader(conn2.getErrorStream()) : null;
                                String errMsg2 = "Eroare la incarcarea prognozei (HTTP " + responseCode2 + ")";
                                if (isr2 != null) {
                                    BufferedReader reader2 = new BufferedReader(isr2);
                                    StringBuilder errBuilder2 = new StringBuilder();
                                    String line2;
                                    while ((line2 = reader2.readLine()) != null) {
                                        errBuilder2.append(line2);
                                    }
                                    errMsg2 += ": " + errBuilder2.toString();
                                }
                                final String finalErrMsg2 = errMsg2;
                                handler.post(() -> textView.setText(finalErrMsg2));
                                return;
                            }

                            BufferedReader reader2 = new BufferedReader(new InputStreamReader(conn2.getInputStream()));
                            StringBuilder builder2 = new StringBuilder();
                            String linie2;
                            while ((linie2 = reader2.readLine()) != null) {
                                builder2.append(linie2);
                            }

                            JSONObject prognozaObj = new JSONObject(builder2.toString());
                            JSONArray dailyForecasts = prognozaObj.getJSONArray("DailyForecasts");
                            StringBuilder rezultatAfisare = new StringBuilder();

                            for (int i = 0; i < dailyForecasts.length(); i++) {
                                JSONObject ziCurenta = dailyForecasts.getJSONObject(i);

                                String data = ziCurenta.optString("Date", "");
                                if (data.contains("T")) {
                                    data = data.substring(0, data.indexOf("T"));
                                }

                                JSONObject temp = ziCurenta.getJSONObject("Temperature");
                                double valoareMin = temp.getJSONObject("Minimum").getDouble("Value");
                                double valoareMax = temp.getJSONObject("Maximum").getDouble("Value");

                                String vremeZi = "";
                                if (ziCurenta.has("Day")) {
                                    vremeZi = ziCurenta.getJSONObject("Day").optString("IconPhrase", "");
                                }

                                rezultatAfisare.append("Ziua ").append(i + 1);
                                if (!data.isEmpty()) {
                                    rezultatAfisare.append(" (").append(data).append(")");
                                }
                                rezultatAfisare.append(":\n")
                                               .append("Min: ").append(valoareMin).append(" °C, ")
                                               .append("Max: ").append(valoareMax).append(" °C\n");
                                if (!vremeZi.isEmpty()) {
                                    rezultatAfisare.append("Vreme: ").append(vremeZi).append("\n");
                                }
                                rezultatAfisare.append("\n");
                            }

                            handler.post(() -> textView.setText(rezultatAfisare.toString()));

                        } else {
                            handler.post(() -> textView.setText("Orasul nu a fost gasit."));
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        handler.post(() -> textView.setText("Eroare: " + e.getMessage()));
                    }
                }
            });
        });
    }
}