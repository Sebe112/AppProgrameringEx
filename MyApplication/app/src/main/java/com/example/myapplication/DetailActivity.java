package com.example.myapplication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Aktivitet der viser detaljer for en valgt begivenhed.
 */
public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Henter Event-objektet der blev sendt med fra MainActivity
        Event event = (Event) getIntent().getSerializableExtra("EVENT_DATA");

        if (event != null) {
            ImageView ivLogo = findViewById(R.id.ivDetailLogo);
            TextView tvName = findViewById(R.id.tvDetailName);
            TextView tvFullDesc = findViewById(R.id.tvDetailFullDesc);

            // Udfylder skærmen med information fra begivenheden
            ivLogo.setImageResource(event.getImageResourceId());
            tvName.setText(event.getName());
            tvFullDesc.setText(event.getFullDescription());

            // Åbner foreningens hjemmeside i en browser
            findViewById(R.id.btnOpenBrowser).setOnClickListener(v -> {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(event.getWebsiteUrl()));
                startActivity(browserIntent);
            });
        }

        // Lukker aktiviteten og går tilbage til listen
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
