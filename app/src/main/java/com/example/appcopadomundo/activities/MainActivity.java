package com.example.appcopadomundo.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.example.appcopadomundo.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.titulo_principal);
        }

        // Mapeia todos os cards
        LinearLayout cardGames = findViewById(R.id.cardGames);
        LinearLayout cardScores = findViewById(R.id.cardScores);
        LinearLayout cardTables = findViewById(R.id.cardTables);
        LinearLayout cardStadiums = findViewById(R.id.cardStadiums);

        // Define os cliques para abrir as respectivas telas
        cardGames.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, GamesActivity.class));
        });

        cardScores.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ScoresActivity.class));
        });

        cardTables.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, TablesActivity.class));
        });

        cardStadiums.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, StadiumsActivity.class));
        });
    }
    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {
        if (item.getItemId() == R.id.action_change_language) {
            // Abre a tela de selecionar idioma
            android.content.Intent intent = new android.content.Intent(MainActivity.this, SelectLanguageActivity.class);
            startActivity(intent);
            // NÃO usamos finish() aqui, pois queremos que o menu continue existindo por baixo
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}