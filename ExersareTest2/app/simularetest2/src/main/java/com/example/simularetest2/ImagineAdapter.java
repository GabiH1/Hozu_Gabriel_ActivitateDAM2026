package com.example.simularetest2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class ImagineAdapter extends BaseAdapter {
    private Context ctx;
    private List<Imagine> imagini;
    private int resursaLayout;

    @Override
    public int getCount() {
        return imagini.size();
    }

    @Override
    public Object getItem(int position) {
        return imagini.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    public ImagineAdapter(Context ctx, List<Imagine> imagini, int resursaLayout) {
        this.ctx = ctx;
        this.imagini = imagini;
        this.resursaLayout = resursaLayout;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater=LayoutInflater.from(ctx);
        View v=inflater.inflate(resursaLayout,parent,false);

        ImageView iv=v.findViewById(R.id.hozu_garbiel_imagine);
        TextView tv=v.findViewById(R.id.hozu_gabriel_descriere);

        Imagine i= (Imagine) getItem(position);

        iv.setImageBitmap(i.getImagine());
        tv.setText(i.getDescriere());
        return v;
    }
}
