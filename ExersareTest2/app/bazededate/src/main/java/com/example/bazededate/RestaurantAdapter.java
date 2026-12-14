package com.example.bazededate;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class RestaurantAdapter extends BaseAdapter {
    private Context ctx;
    private List<Restaurant> restaurante;
    private int resursaLayout;

    public RestaurantAdapter(Context ctx, List<Restaurant> restaurante, int resursaLayout) {
        this.ctx = ctx;
        this.restaurante = restaurante;
        this.resursaLayout = resursaLayout;
    }

    @Override
    public int getCount() {
        return restaurante.size();
    }

    @Override
    public Object getItem(int position) {
        return restaurante.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater=LayoutInflater.from(ctx);
        View v=inflater.inflate(resursaLayout,parent,false);

        TextView numeTV=v.findViewById(R.id.numeTV);
        TextView tipTV=v.findViewById(R.id.tipTV);
        TextView nivelTV=v.findViewById(R.id.nivelTV);
        TextView areTerasaTV=v.findViewById(R.id.AreTerasaTV);
        TextView acceptaRezervariTV=v.findViewById(R.id.AcceptaRezervari);
        TextView ratingR=v.findViewById(R.id.rating);

        Restaurant r= (Restaurant) getItem(position);

        numeTV.setText(r.getNume());
        tipTV.setText(r.getTipBucatarie());
        nivelTV.setText(r.getNivelPret());
        areTerasaTV.setText(r.isAreTerasa()?"Are Terasa":"Nu are terasa");
        acceptaRezervariTV.setText(r.isAcceptaRezervari()?"Accepta rezervari":"NU accepta rezervari");
        ratingR.setText(Float.toString(r.getRating()));
        return v;
    }
}
