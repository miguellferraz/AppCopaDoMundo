package com.example.appcopadomundo.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.appcopadomundo.R;
import com.example.appcopadomundo.activities.StadiumDetailActivity;
import com.example.appcopadomundo.models.Stadium;
import java.util.List;

public class StadiumAdapter extends RecyclerView.Adapter<StadiumAdapter.StadiumViewHolder> {

    private final List<Stadium> stadiumList;

    public StadiumAdapter(List<Stadium> stadiumList) {
        this.stadiumList = stadiumList;
    }

    @NonNull
    @Override
    public StadiumViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_stadium, parent, false);
        return new StadiumViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StadiumViewHolder holder, int position) {
        Stadium stadium = stadiumList.get(position);

        holder.textName.setText(stadium.getName());
        holder.textCity.setText(stadium.getCity());
        holder.imageStadium.setImageResource(stadium.getImageResource());

        // AQUI ESTÁ A ALTERAÇÃO: Adicionamos o evento de clique no item da lista
        holder.itemView.setOnClickListener(v -> {
            Context context = v.getContext(); // Pega o contexto da tela atual

            // Cria a "viagem" para a StadiumDetailActivity
            Intent intent = new Intent(context, StadiumDetailActivity.class);

            // Coloca o objeto do estádio clicado dentro da Intent (o nosso pacote)
            intent.putExtra("stadium_data", stadium);

            // Inicia a nova tela
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return stadiumList.size();
    }

    public static class StadiumViewHolder extends RecyclerView.ViewHolder {
        ImageView imageStadium;
        TextView textName;
        TextView textCity;

        public StadiumViewHolder(@NonNull View itemView) {
            super(itemView);
            imageStadium = itemView.findViewById(R.id.imageStadium);
            textName = itemView.findViewById(R.id.textStadiumName);
            textCity = itemView.findViewById(R.id.textStadiumCity);
        }
    }
}