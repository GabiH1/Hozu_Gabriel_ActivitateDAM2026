package com.example.simularetest2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class DestinatieAdapter extends BaseAdapter {
    private Context ctx;
    private List<Destinatie> destinatii;
    private int resursaLayout;

    public DestinatieAdapter(Context ctx, List<Destinatie> destinatii, int resursaLayout) {
        this.ctx = ctx;
        this.destinatii = destinatii;
        this.resursaLayout = resursaLayout;
    }

    @Override
    public int getCount() {
        return destinatii.size();
    }

    @Override
    public Object getItem(int position) {
        return destinatii.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater= LayoutInflater.from(ctx);
        View v=inflater.inflate(resursaLayout,parent,false);

        TextView orasTV=v.findViewById(R.id.hozu_gabriel_orasTV);
        TextView categorieTV=v.findViewById(R.id.hozu_gabriel_categorieTV);
        TextView esteVizitatTV=v.findViewById(R.id.hozu_gabriel_esteVizitatTV);
        TextView ratingTV=v.findViewById(R.id.hozu_gabriel_ratingTV);
        TextView pretTV=v.findViewById(R.id.hozu_gabriel_pretTV);

        Destinatie destinatie= (Destinatie) getItem(position);

        orasTV.setText(destinatie.getOras());
        categorieTV.setText(destinatie.getCategorie());
        esteVizitatTV.setText(destinatie.isEsteVizate()?"Este vizitat":"Nu este vizitat");
        ratingTV.setText(Float.toString(destinatie.getRating()));
        pretTV.setText(Double.toString(destinatie.getBuget()));

        return v;
    }
}
