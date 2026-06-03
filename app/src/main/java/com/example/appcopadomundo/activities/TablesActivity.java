package com.example.appcopadomundo.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.appcopadomundo.R;
import com.example.appcopadomundo.adapters.ClassificacaoAdapter;
import com.example.appcopadomundo.database.GrupoSelecaoModel;
import com.example.appcopadomundo.database.GrupoSelecaoPojo;
import java.util.List;

public class TablesActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tables);

        // Configura a barra superior (já usando a tradução que fizemos!)
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.title_tables);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // 1. Liga o RecyclerView do XML com o Java
        RecyclerView recyclerView = findViewById(R.id.recyclerViewTables);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 2. Busca os dados do Banco de Dados (Neste caso, 1 = Grupo A)
        GrupoSelecaoModel model = new GrupoSelecaoModel(this);
        List<GrupoSelecaoPojo> listaGrupoA = model.getClassificacaoPorGrupo(1);

        // 3. Conecta os dados no Adapter e joga na tela
        ClassificacaoAdapter adapter = new ClassificacaoAdapter(listaGrupoA);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}