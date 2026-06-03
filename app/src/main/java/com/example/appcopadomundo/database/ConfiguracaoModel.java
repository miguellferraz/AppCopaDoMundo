package com.example.appcopadomundo.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class ConfiguracaoModel {
    private final ConexaoSQLite conexao;

    public ConfiguracaoModel(Context context) {
        conexao = new ConexaoSQLite(context);
    }

    // Método para salvar ou atualizar o idioma
    public void salvarIdioma(String idiomaCode) {

        // 1º PASSO: Verifica se já existe uma configuração ANTES de abrir para escrever
        String currentIdioma = getIdiomaSelecionado();

        // 2º PASSO: Agora sim, abre o banco no modo de escrita
        SQLiteDatabase db = conexao.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(ConfiguracaoDDL.COLUNA_IDIOMA, idiomaCode);

        if (currentIdioma == null) {
            // INSERT: Primeira vez que o usuário escolhe a língua
            db.insert(ConfiguracaoDDL.TABELA_CONFIGURACAO, null, values);
        } else {
            // UPDATE: Alguma outra vez que o usuário troca a língua
            db.update(ConfiguracaoDDL.TABELA_CONFIGURACAO, values, ConfiguracaoDDL.COLUNA_ID + " = 1", null);
        }

        // 3º PASSO: Fecha o banco com segurança
        db.close();
    }

    // Método para resgatar o idioma selecionado
    public String getIdiomaSelecionado() {
        SQLiteDatabase db = conexao.getReadableDatabase();
        String idioma = null;

        Cursor cursor = db.rawQuery("SELECT " + ConfiguracaoDDL.COLUNA_IDIOMA + " FROM " + ConfiguracaoDDL.TABELA_CONFIGURACAO + " LIMIT 1", null);

        if (cursor.moveToFirst()) {
            idioma = cursor.getString(0);
        }

        cursor.close();
        db.close();

        return idioma;
    }
}