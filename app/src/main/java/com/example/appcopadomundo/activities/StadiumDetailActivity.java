package com.example.appcopadomundo.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.appcopadomundo.R;
import com.example.appcopadomundo.models.Stadium;

public class StadiumDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stadium_detail);

        // Ativa a seta de voltar no topo
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Recupera os dados ("pacote") enviados da tela de lista
        Stadium stadium = (Stadium) getIntent().getSerializableExtra("stadium_data");

        // Mapeia os elementos visuais
        ImageView imageStadium = findViewById(R.id.imageDetailStadium);
        TextView textName = findViewById(R.id.textDetailName);
        TextView textCity = findViewById(R.id.textDetailCity);

        // Se os dados chegaram certinho, preenche a tela
        if (stadium != null) {
            imageStadium.setImageResource(stadium.getImageResource());
            textName.setText(stadium.getName());
            textCity.setText(stadium.getCity());

            // Coloca o nome do estádio na barra superior
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle(stadium.getName());
            }
        }
    }

    // Faz a seta de voltar funcionar
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}