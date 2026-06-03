package com.example.appcopadomundo.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;

public class GrupoModel {
    private final ConexaoSQLite conexao;

    public GrupoModel(Context context) {
        conexao = new ConexaoSQLite(context);
    }

    // Método para buscar todos os grupos cadastrados no banco
    public List<GrupoPojo> getTodosGrupos() {
        List<GrupoPojo> lista = new ArrayList<>();
        SQLiteDatabase db = conexao.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + GrupoDDL.TABELA_GRUPO, null);

        if (cursor.moveToFirst()) {
            do {
                GrupoPojo grupo = new GrupoPojo();
                grupo.setId(cursor.getInt(cursor.getColumnIndexOrThrow(GrupoDDL.COLUNA_ID)));
                grupo.setNome(cursor.getString(cursor.getColumnIndexOrThrow(GrupoDDL.COLUNA_NOME)));
                lista.add(grupo);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return lista;
    }
}