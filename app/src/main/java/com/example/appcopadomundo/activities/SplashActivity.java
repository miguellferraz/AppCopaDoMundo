package com.example.appcopadomundo.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import com.example.appcopadomundo.R;
import com.example.appcopadomundo.database.ConfiguracaoModel; // Importação do Model

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        if(getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            // 8ª ITERAÇÃO: Consulta o ConfiguracaoModel para verificar se já existe idioma
            ConfiguracaoModel model = new ConfiguracaoModel(SplashActivity.this);
            String idiomaSalvo = model.getIdiomaSelecionado();

            Intent intent;
            if (idiomaSalvo != null) {
                // Se houver uma língua selecionada, carrega a próxima tela
                // Nota: O slide cita GrupoSelecaoActivity, mas por enquanto vamos para a MainActivity
                intent = new Intent(SplashActivity.this, MainActivity.class);
            } else {
                // Se não houver, carrega a tela de idiomas
                intent = new Intent(SplashActivity.this, SelectLanguageActivity.class);
            }
            startActivity(intent);
            finish();
        }, 5000);
    }
}