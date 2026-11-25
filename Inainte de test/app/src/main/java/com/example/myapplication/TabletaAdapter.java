package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class TabletaAdapter extends BaseAdapter {
    private List<Tableta> tablete;
    private Context ctx;
    private int resursaLayout;

    public TabletaAdapter(List<Tableta> tablete, Context ctx, int resursaLayout) {
        this.tablete = tablete;
        this.ctx = ctx;
        this.resursaLayout = resursaLayout;
    }

    @Override
    public int getCount() {
        return tablete.size();
    }

    @Override
    public Object getItem(int position) {
        return tablete.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater= LayoutInflater.from(ctx);
        View v=inflater.inflate(resursaLayout,parent,false);
        TextView idTv=v.findViewById(R.id.IdTv);
        TextView modelTv=v.findViewById(R.id.ModelTv);
        TextView spatiuTv=v.findViewById(R.id.SpatiuTv);
        TextView oledTv=v.findViewById(R.id.OledTv);

        Tableta t=tablete.get(position);

        idTv.setText(String.valueOf(t.getIdTableta()));
        modelTv.setText(t.getModel());
        spatiuTv.setText(String.valueOf(t.getSpatiuMemorie()));
        oledTv.setText(t.isEsteOled()?"Este Oled":"Nu este Oled");

        return v;
    }
}
