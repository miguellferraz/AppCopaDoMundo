package com.example.appcopadomundo.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;

public class SelecaoModel {
    private final ConexaoSQLite conexao;

    public SelecaoModel(Context context) {
        conexao = new ConexaoSQLite(context);
    }

    public List<SelecaoPojo> getTodasSelecoes() {
        List<SelecaoPojo> lista = new ArrayList<>();
        SQLiteDatabase db = conexao.getReadableDatabase();

        // Faz o SELECT de todos os dados da tabela
        Cursor cursor = db.rawQuery("SELECT * FROM " + SelecaoDDL.TABELA_SELECAO, null);

        // Se houver resultados, percorre linha por linha
        if (cursor.moveToFirst()) {
            do {
                SelecaoPojo selecao = new SelecaoPojo();

                // Mapeia as colunas do banco para os atributos do POJO
                selecao.setId(cursor.getInt(cursor.getColumnIndexOrThrow(SelecaoDDL.COLUNA_ID)));
                selecao.setNome(cursor.getString(cursor.getColumnIndexOrThrow(SelecaoDDL.COLUNA_NOME)));

                // Converte a String do banco de volta para o Enum
                String codigoStr = cursor.getString(cursor.getColumnIndexOrThrow(SelecaoDDL.COLUNA_CODIGO));
                selecao.setCodigo(CodigoSelecaoEnum.valueOf(codigoStr));

                // Adiciona a seleção à lista
                lista.add(selecao);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return lista;
    }
}