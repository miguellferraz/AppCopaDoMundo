package com.example.appcopadomundo.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

import com.example.appcopadomundo.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Mapeia o botão/card de "Estádios"
        LinearLayout cardStadiums = findViewById(R.id.cardStadiums);

        // Configura o clique para abrir a StadiumsActivity
        cardStadiums.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, StadiumsActivity.class);
            startActivity(intent);
        });

    }
}