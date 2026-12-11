package com.example.myapplication6;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CountryDetailsActivity extends AppCompatActivity {

    ImageView countryImage;
    TextView countryName, countryDescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_country_details);

        countryImage = findViewById(R.id.countryImage);
        countryName = findViewById(R.id.countryName);
        countryDescription = findViewById(R.id.countryDescription);

        // Receive data from Intent
        String name = getIntent().getStringExtra("country_name");

        int image = getIntent().getIntExtra("country_image", 0);

        // Display country information
        countryName.setText(name);
        countryImage.setImageResource(image);

        // Set description
        String description = "";

        if (name.equals("India")) {
            description = "India is a country in South Asia.";
        }
        else if (name.equals("Dubai")) {
            description = "Dubai is a famous city in UAE.";
        }
        else if (name.equals("China")) {
            description = "China is a country in East Asia.";
        }
        else if (name.equals("USA")) {
            description = "USA is a country in North America.";
        }
        else if (name.equals("United Kingdom")) {
            description = "United Kingdom is a country in Europe.";
        }
        else if (name.equals("Switzerland")) {
            description = "Switzerland is famous for its mountains.";
        }
        else if (name.equals("Singapore")) {
            description = "Singapore is an island country in Asia.";
        }
        else if (name.equals("Russia")) {
            description = "Russia is the largest country by area.";
        }
        else if (name.equals("Brazil")) {
            description = "Brazil is a country in South America.";
        }
        else if (name.equals("South Africa")) {
            description = "South Africa is in southern Africa.";
        }

        countryDescription.setText(description);
    }
}