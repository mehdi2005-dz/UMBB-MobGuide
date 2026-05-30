package com.example.myapplication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class DetailsDActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_departement_detail);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        
        String name = getIntent().getStringExtra("name");
        String description = getIntent().getStringExtra("description");
        int logo = getIntent().getIntExtra("logo", 0);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(name);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ImageView imageView = findViewById(R.id.detail_img_d);
        TextView nameView = findViewById(R.id.detail_name_d);
        TextView descriptionView = findViewById(R.id.detail_description_d);

        nameView.setText(name);
        
        // Render HTML formatting (like bold and bullet points)
        if (description != null) {
            descriptionView.setText(Html.fromHtml(description, Html.FROM_HTML_MODE_LEGACY));
        }

        if (logo != 0) {
            imageView.setImageResource(logo);
        } else {
            imageView.setImageResource(R.mipmap.logo_umbb);
        }

        setupFooter();
    }

    private void setupFooter() {
        LinearLayout footerMap = findViewById(R.id.footer_map);
        footerMap.setOnClickListener(v -> {
            String uri = "geo:36.7628,3.4697?q=Université+M'Hamed+Bougara+Boumerdes";
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
            intent.setPackage("com.google.android.apps.maps");
            try {
                startActivity(intent);
            } catch (Exception e) {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(uri)));
            }
        });

        LinearLayout footerEmail = findViewById(R.id.footer_email);
        footerEmail.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:contact@univ-boumerdes.dz"));
            intent.putExtra(Intent.EXTRA_SUBJECT, "Inquiry from MobGuide App");
            try {
                startActivity(Intent.createChooser(intent, "Send Email"));
            } catch (Exception e) {
                Toast.makeText(DetailsDActivity.this, "No email app found", Toast.LENGTH_SHORT).show();
            }
        });

        LinearLayout footerPhone = findViewById(R.id.footer_phone);
        footerPhone.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:+21324795101"));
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
