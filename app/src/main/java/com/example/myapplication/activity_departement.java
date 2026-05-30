package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;

public class activity_departement extends AppCompatActivity {
    ArrayList<name_departement> list = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_departement);

        Toolbar toolbar = findViewById(R.id.toolbar_d);
        setSupportActionBar(toolbar);
        
        String facultyName = getIntent().getStringExtra("facultyName");
        
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(getString(R.string.title_departments) + " - " + (facultyName != null ? facultyName : "UMBB"));
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Filter departments and assign faculty-specific logos
        if (getString(R.string.igee_name).equals(facultyName)) {
            list.add(new name_departement(getString(R.string.dept_electrical), getString(R.string.dept_electrical_desc), R.mipmap.igee));
            list.add(new name_departement(getString(R.string.dept_electronics), getString(R.string.dept_electronics_desc), R.mipmap.igee));
            list.add(new name_departement(getString(R.string.dept_telecom), getString(R.string.dept_telecom_desc), R.mipmap.igee));
        } else if (getString(R.string.ingm_name).equals(facultyName)) {
            list.add(new name_departement(getString(R.string.dept_civil), getString(R.string.dept_civil_desc), R.mipmap.ingm));
            list.add(new name_departement(getString(R.string.dept_hydraulic), getString(R.string.dept_hydraulic_desc), R.mipmap.ingm));
            list.add(new name_departement(getString(R.string.dept_architecture), getString(R.string.dept_architecture_desc), R.mipmap.ingm));
        } else if (getString(R.string.inh_name).equals(facultyName)) {
            list.add(new name_departement(getString(R.string.dept_drilling), getString(R.string.dept_drilling_desc), R.mipmap.inh));
            list.add(new name_departement(getString(R.string.dept_refining), getString(R.string.dept_refining_desc), R.mipmap.inh));
            list.add(new name_departement(getString(R.string.dept_process_eng), getString(R.string.dept_process_eng_desc), R.mipmap.inh));
            list.add(new name_departement(getString(R.string.dept_transport_equip), getString(R.string.dept_transport_equip_desc), R.mipmap.inh));
        } else if (getString(R.string.inim_name).equals(facultyName)) {
            list.add(new name_departement(getString(R.string.dept_cs), getString(R.string.dept_cs_desc), R.mipmap.inim));
            list.add(new name_departement(getString(R.string.dept_math), getString(R.string.dept_math_desc), R.mipmap.inim));
            list.add(new name_departement(getString(R.string.dept_physics), getString(R.string.dept_physics_desc), R.mipmap.inim));
            list.add(new name_departement(getString(R.string.dept_chemistry), getString(R.string.dept_chemistry_desc), R.mipmap.inim));
            list.add(new name_departement(getString(R.string.dept_biology), getString(R.string.dept_biology_desc), R.mipmap.inim));
        }

        AdapterD adapter = new AdapterD(this, list);
        ListView listView = findViewById(R.id.listView_departement);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            name_departement department = list.get(position);
            Intent intent = new Intent(activity_departement.this, DetailsDActivity.class);
            intent.putExtra("name", department.name);
            intent.putExtra("description", department.description);
            intent.putExtra("logo", department.logo);
            startActivity(intent);
        });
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
