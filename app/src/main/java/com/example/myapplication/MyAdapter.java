package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class MyAdapter extends BaseAdapter implements Filterable {
    Context context;
    ArrayList<name_faculte> list;
    ArrayList<name_faculte> filteredList;

    public MyAdapter(Context context, ArrayList<name_faculte> list) {
        this.context = context;
        this.list = list;
        this.filteredList = list;
    }

    @Override
    public int getCount() {
        return filteredList.size();
    }

    @Override
    public Object getItem(int i) {
        return filteredList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        name_faculte programmingLanguage = filteredList.get(i);
        if (view == null) {
            LayoutInflater layoutInflater = LayoutInflater.from(context);
            view = layoutInflater.inflate(R.layout.simple_items, viewGroup, false);
        }
        ImageView imageView = view.findViewById(R.id.img);
        TextView textView = view.findViewById(R.id.txt);
        TextView discription = view.findViewById(R.id.discription);

        imageView.setImageResource(programmingLanguage.logo);
        textView.setText(programmingLanguage.name);
        discription.setText(programmingLanguage.description);

        return view;
    }

    @Override
    public Filter getFilter() {
        return new Filter() {
            @Override
            protected FilterResults performFiltering(CharSequence constraint) {
                String charString = constraint.toString();
                if (charString.isEmpty()) {
                    filteredList = list;
                } else {
                    ArrayList<name_faculte> filtered = new ArrayList<>();
                    for (name_faculte row : list) {
                        if (row.name.toLowerCase().contains(charString.toLowerCase())) {
                            filtered.add(row);
                        }
                    }
                    filteredList = filtered;
                }
                FilterResults filterResults = new FilterResults();
                filterResults.values = filteredList;
                return filterResults;
            }

            @Override
            protected void publishResults(CharSequence constraint, FilterResults results) {
                filteredList = (ArrayList<name_faculte>) results.values;
                notifyDataSetChanged();
            }
        };
    }
}
