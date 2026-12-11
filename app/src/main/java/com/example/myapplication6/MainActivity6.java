package com.example.myapplication6;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity6 extends AppCompatActivity {

    LinearLayout dubai, uk, usa, switzerland, singapore;
    LinearLayout china, russia, brazil, southafrica, india;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main6);

        // Connect XML layouts
        dubai = findViewById(R.id.dubai);
        uk = findViewById(R.id.uk);
        usa = findViewById(R.id.usa);
        switzerland = findViewById(R.id.switzerland);
        singapore = findViewById(R.id.singapore);
        china = findViewById(R.id.china);
        russia = findViewById(R.id.russia);
        brazil = findViewById(R.id.brazil);
        southafrica = findViewById(R.id.southafrica);
        india = findViewById(R.id.india);

        // Dubai click
        dubai.setOnClickListener(v ->
                openCountry("Dubai", R.drawable.dubai));

        // UK click
        uk.setOnClickListener(v ->
                openCountry("United Kingdom", R.drawable.uk));

        // USA click
        usa.setOnClickListener(v ->
                openCountry("USA", R.drawable.usa));

        // Switzerland click
        switzerland.setOnClickListener(v ->
                openCountry("Switzerland", R.drawable.switzerland));

        // Singapore click
        singapore.setOnClickListener(v ->
                openCountry("Singapore", R.drawable.singapore));

        // China click
        china.setOnClickListener(v ->
                openCountry("China", R.drawable.china));

        // Russia click
        russia.setOnClickListener(v ->
                openCountry("Russia", R.drawable.russia));

        // Brazil click
        brazil.setOnClickListener(v ->
                openCountry("Brazil", R.drawable.brazil));

        // South Africa click
        southafrica.setOnClickListener(v ->
                openCountry("South Africa", R.drawable.southafrica));

        // India click
        india.setOnClickListener(v ->
                openCountry("India", R.drawable.india));
    }

    // Common method for all countries
    private void openCountry(String name, int image) {

        Intent intent = new Intent(
                MainActivity6.this,
                CountryDetailsActivity.class
        );

        intent.putExtra("country_name", name);
        intent.putExtra("country_image", image);

        startActivity(intent);
    }
}