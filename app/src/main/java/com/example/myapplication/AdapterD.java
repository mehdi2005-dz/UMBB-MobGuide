package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class AdapterD extends BaseAdapter {
    Context context;
    ArrayList<name_departement> list;

    public AdapterD(Context context, ArrayList<name_departement> list) {
        this.context = context;
        this.list = list;
    }

    @Override
    public int getCount() { return list.size(); }
    @Override
    public Object getItem(int i) { return list.get(i); }
    @Override
    public long getItemId(int i) { return i; }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.simple_items_d, viewGroup, false);
        }
        name_departement item = list.get(i);
        TextView title = view.findViewById(R.id.name_departement);
        TextView desc = view.findViewById(R.id.discription_departement);
        ImageView img = view.findViewById(R.id.img_departement);

        title.setText(item.name);
        desc.setText(item.description);
        
        if (item.logo != 0) {
            img.setImageResource(item.logo);
        } else {
            img.setImageResource(R.mipmap.logo_umbb);
        }

        return view;
    }
}
