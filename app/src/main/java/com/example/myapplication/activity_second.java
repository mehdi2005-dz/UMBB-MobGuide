package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.ListView;
import androidx.appcompat.widget.SearchView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;

public class activity_second extends AppCompatActivity {
    ArrayList<name_faculte> list = new ArrayList<>();
    MyAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(getString(R.string.title_faculties));
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        list.add(new name_faculte(getString(R.string.igee_name), getString(R.string.igee_desc), R.mipmap.igee,R.mipmap.igee1));
        list.add(new name_faculte(getString(R.string.ingm_name), getString(R.string.ingm_desc), R.mipmap.ingm,R.mipmap.ingm1));
        list.add(new name_faculte(getString(R.string.inh_name), getString(R.string.inh_desc), R.mipmap.inh,R.mipmap.inh1));
        list.add(new name_faculte(getString(R.string.inim_name), getString(R.string.inim_desc), R.mipmap.inim,R.mipmap.inim1));
        
        adapter = new MyAdapter(this, list);
        ListView listView = findViewById(R.id.listView);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            name_faculte faculty = (name_faculte) adapter.getItem(position);
            Intent intent = new Intent(activity_second.this, DetailActivity.class);
            intent.putExtra("name", faculty.name);
            intent.putExtra("description", faculty.description);
            intent.putExtra("logo", faculty.logo);
            intent.putExtra("logo", faculty.photo);
            startActivity(intent);
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_name, menu);
        
        MenuItem searchItem = menu.findItem(R.id.action_search);
        SearchView searchView = (SearchView) searchItem.getActionView();

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.getFilter().filter(newText);
                return false;
            }
        });

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
