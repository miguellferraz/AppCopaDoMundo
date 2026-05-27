package com.example.appcopadomundo.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appcopadomundo.R;
import com.example.appcopadomundo.adapters.StadiumAdapter;
import com.example.appcopadomundo.models.Stadium;
import java.util.ArrayList;
import java.util.List;

public class StadiumsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private StadiumAdapter adapter;
    private List<Stadium> stadiumList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stadiums); // Deve ser a primeira linha após o super!

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Estádios");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        recyclerView = findViewById(R.id.recyclerViewStadiums);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Popula os dados mockados
        mockData();

        // Configura o Adapter
        adapter = new StadiumAdapter(stadiumList);
        recyclerView.setAdapter(adapter);
    }

    private void mockData() {
        stadiumList = new ArrayList<>();

        stadiumList.add(new Stadium("Mercedes-Benz Stadium", "Atlanta, GA", R.drawable.atlanta));
        stadiumList.add(new Stadium("Gillette Stadium", "Foxborough, MA", R.drawable.boston));
        stadiumList.add(new Stadium("Estadio Azteca", "Cidade do México, MEX", R.drawable.cidadedelmexico));
        stadiumList.add(new Stadium("AT&T Stadium", "Arlington, TX", R.drawable.dallas));
        stadiumList.add(new Stadium("Lincoln Financial Field", "Philadelphia, PA", R.drawable.filadelfia));
        stadiumList.add(new Stadium("Estadio Akron", "Guadalajara, MEX", R.drawable.guadalajara));
        stadiumList.add(new Stadium("NRG Stadium", "Houston, TX", R.drawable.houston));
        stadiumList.add(new Stadium("Arrowhead Stadium", "Kansas City, MO", R.drawable.kansas));
        stadiumList.add(new Stadium("Hard Rock Stadium", "Miami Gardens, FL", R.drawable.miami));
        stadiumList.add(new Stadium("Estadio BBVA", "Monterrey, MEX", R.drawable.monterrey));
        stadiumList.add(new Stadium("MetLife Stadium", "New York / New Jersey", R.drawable.novayork));
        stadiumList.add(new Stadium("Levi's Stadium", "Santa Clara, CA", R.drawable.sanfrancisco));
        stadiumList.add(new Stadium("Lumen Field", "Seattle, WA", R.drawable.seattle));
        stadiumList.add(new Stadium("BMO Field", "Toronto, ON, CAN", R.drawable.toronto));
        stadiumList.add(new Stadium("BC Place", "Vancouver, BC, CAN", R.drawable.vancouver));
    }

    // Gerencia o clique no botão de voltar da Action Bar
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}