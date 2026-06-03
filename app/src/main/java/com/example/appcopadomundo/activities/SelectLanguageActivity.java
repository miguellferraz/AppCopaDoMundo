package com.example.appcopadomundo.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

import com.example.appcopadomundo.R;
import com.example.appcopadomundo.database.ConfiguracaoModel;

public class SelectLanguageActivity extends AppCompatActivity {

    private RadioGroup radioGroupLanguages;
    private Button btnContinue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_language);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        radioGroupLanguages = findViewById(R.id.radioGroupLanguages);
        btnContinue = findViewById(R.id.btnContinue);

        btnContinue.setOnClickListener(v -> {
            int selectedId = radioGroupLanguages.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(this, "Por favor, selecione um idioma", Toast.LENGTH_SHORT).show();
            } else {
                // Define o português como padrão
                String languageTag = "pt";

                // Verifica qual botão foi clicado
                if (selectedId == R.id.radioEn) {
                    languageTag = "en";
                } else if (selectedId == R.id.radioEs) {
                    languageTag = "es";
                } else if (selectedId == R.id.radioDe) {
                    languageTag = "de"; // Alemão
                } else if (selectedId == R.id.radioFr) {
                    languageTag = "fr"; // Francês
                } else if (selectedId == R.id.radioIt) {
                    languageTag = "it"; // Italiano
                } else if (selectedId == R.id.radioRu) {
                    languageTag = "ru"; // Russo
                } else if (selectedId == R.id.radioJa) {
                    languageTag = "ja"; // Japonês
                }

                // Aplica o novo idioma no aplicativo inteiro
                LocaleListCompat appLocale = LocaleListCompat.forLanguageTags(languageTag);
                AppCompatDelegate.setApplicationLocales(appLocale);

                // 7ª ITERAÇÃO: Utiliza o model ConfiguracaoModel para gravar na tabela
                // O método salvarIdioma que criamos já verifica se deve fazer Insert ou Update!
                ConfiguracaoModel model = new ConfiguracaoModel(SelectLanguageActivity.this);
                model.salvarIdioma(languageTag);

                // Navega para a próxima tela
                Intent intent = new Intent(SelectLanguageActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
