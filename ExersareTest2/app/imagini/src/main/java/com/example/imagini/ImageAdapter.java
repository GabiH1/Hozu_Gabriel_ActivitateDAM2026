package com.example.imagini;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class ImageAdapter extends BaseAdapter {
    private List<Imagini> imagini;
    private Context ctx;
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
    public ImageAdapter(Context ctx, int resursaLayout, List<Imagini> imagini) {
        this.ctx = ctx;
        this.resursaLayout = resursaLayout;
        this.imagini = imagini;
    }


    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater=LayoutInflater.from(ctx);
        View v=inflater.inflate(resursaLayout,parent,false);

        ImageView iv=v.findViewById(R.id.imaginiIV);
        TextView tv=v.findViewById(R.id.textTV);

        Imagini img=imagini.get(position);
        iv.setImageBitmap(img.getImagine());
        tv.setText(img.getTextAfisat());

        return v;
    }
}
