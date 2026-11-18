package com.example.exersare2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import java.util.List;

public class ImagineAdapter extends BaseAdapter {
    private List<ImaginiHangare> imagini;
    private Context ctx;
    private int resursaLayout;

    public ImagineAdapter(Context ctx, int resursaLayout,List<ImaginiHangare> imagini) {
        this.imagini = imagini;
        this.ctx = ctx;
        this.resursaLayout = resursaLayout;
    }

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

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater=LayoutInflater.from(ctx);
        View v=inflater.inflate(resursaLayout,parent,false);


        ImageView iv=v.findViewById(R.id.imagineIV);
        TextView tv=v.findViewById(R.id.textTV);

        ImaginiHangare imagine=(ImaginiHangare)getItem(position);
        iv.setImageBitmap(imagine.getImagine());
        tv.setText(imagine.getTextAfisat());
        return v;
    }
}
