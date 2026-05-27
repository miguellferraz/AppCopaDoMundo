package com.example.appcopadomundo.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.appcopadomundo.R;
import com.example.appcopadomundo.models.Stadium;
import java.util.List;

public class StadiumAdapter extends RecyclerView.Adapter<StadiumAdapter.StadiumViewHolder> {

    private List<Stadium> stadiumList;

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