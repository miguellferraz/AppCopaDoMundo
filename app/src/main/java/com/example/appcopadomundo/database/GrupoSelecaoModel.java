package com.example.appcopadomundo.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;

public class GrupoSelecaoModel {
    private final ConexaoSQLite conexao;

    public GrupoSelecaoModel(Context context) {
        conexao = new ConexaoSQLite(context);
    }

    // Busca as equipas de um grupo específico, ordenadas por pontos
    public List<GrupoSelecaoPojo> getClassificacaoPorGrupo(int idGrupo) {
        List<GrupoSelecaoPojo> lista = new ArrayList<>();
        SQLiteDatabase db = conexao.getReadableDatabase();

        // Query com JOIN para trazer os dados da Seleção junto com a pontuação
        String query = "SELECT gs.*, s." + SelecaoDDL.COLUNA_NOME + ", s." + SelecaoDDL.COLUNA_CODIGO +
                " FROM " + GrupoSelecaoDDL.TABELA_GRUPO_SELECAO + " gs " +
                " INNER JOIN " + SelecaoDDL.TABELA_SELECAO + " s ON gs.id_selecao = s.id " +
                " WHERE gs.id_grupo = ? " +
                " ORDER BY gs.pontos DESC";

        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(idGrupo)});

        if (cursor.moveToFirst()) {
            do {
                GrupoSelecaoPojo gs = new GrupoSelecaoPojo();
                gs.setIdGrupo(cursor.getInt(cursor.getColumnIndexOrThrow(GrupoSelecaoDDL.COLUNA_ID_GRUPO)));
                gs.setIdSelecao(cursor.getInt(cursor.getColumnIndexOrThrow(GrupoSelecaoDDL.COLUNA_ID_SELECAO)));
                gs.setPontos(cursor.getInt(cursor.getColumnIndexOrThrow(GrupoSelecaoDDL.COLUNA_PONTOS)));

                // Monta o objeto da seleção que veio no JOIN
                SelecaoPojo selecao = new SelecaoPojo();
                selecao.setId(gs.getIdSelecao());
                selecao.setNome(cursor.getString(cursor.getColumnIndexOrThrow(SelecaoDDL.COLUNA_NOME)));
                selecao.setCodigo(CodigoSelecaoEnum.valueOf(cursor.getString(cursor.getColumnIndexOrThrow(SelecaoDDL.COLUNA_CODIGO))));

                gs.setSelecao(selecao);
                lista.add(gs);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return lista;
    }
}