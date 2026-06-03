package com.example.appcopadomundo.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.appcopadomundo.R;
import com.example.appcopadomundo.database.GrupoSelecaoPojo;
import java.util.List;

public class ClassificacaoAdapter extends RecyclerView.Adapter<ClassificacaoAdapter.ClassificacaoViewHolder> {

    private final List<GrupoSelecaoPojo> listaClassificacao;

    public ClassificacaoAdapter(List<GrupoSelecaoPojo> listaClassificacao) {
        this.listaClassificacao = listaClassificacao;
    }

    @NonNull
    @Override
    public ClassificacaoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_classificacao, parent, false);
        return new ClassificacaoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ClassificacaoViewHolder holder, int position) {
        GrupoSelecaoPojo item = listaClassificacao.get(position);

        // Define a posição (adiciona +1 porque as listas começam no 0)
        holder.textPosicao.setText((position + 1) + "º");

        // Pega o nome da seleção que fizemos no JOIN do banco de dados
        holder.textNome.setText(item.getSelecao().getNome());

        // Define os pontos
        holder.textPontos.setText(item.getPontos() + " pts");
    }

    @Override
    public int getItemCount() {
        return listaClassificacao.size();
    }

    public static class ClassificacaoViewHolder extends RecyclerView.ViewHolder {
        TextView textPosicao;
        TextView textNome;
        TextView textPontos;

        public ClassificacaoViewHolder(@NonNull View itemView) {
            super(itemView);
            textPosicao = itemView.findViewById(R.id.textPosicao);
            textNome = itemView.findViewById(R.id.textNomeSelecao);
            textPontos = itemView.findViewById(R.id.textPontos);
        }
    }
}