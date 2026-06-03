package com.example.appcopadomundo.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.appcopadomundo.R;

public class GamesActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_games);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Jogos");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}