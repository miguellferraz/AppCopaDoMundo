package com.example.appcopadomundo.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class ConexaoSQLite extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "copa2026.db";
    private static final int DATABASE_VERSION = 4;

    public ConexaoSQLite(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Criação das tabelas
        db.execSQL(ConfiguracaoDDL.getCreateTable());
        db.execSQL(SelecaoDDL.getCreateTable());
        db.execSQL(GrupoDDL.getCreateTable());
        db.execSQL(GrupoSelecaoDDL.getCreateTable()); // NOVA TABELA

        // Inserção de dados iniciais das Seleções
        db.execSQL(SelecaoDML.getInsertBrasil());
        db.execSQL(SelecaoDML.getInsertPortugal());
        db.execSQL(SelecaoDML.getInsertArgentina());

        // Inserção de dados iniciais dos Grupos
        db.execSQL(GrupoDML.getInsertGrupoA());
        db.execSQL(GrupoDML.getInsertGrupoB());
        db.execSQL(GrupoDML.getInsertGrupoC());

        // Inserção das ligações Grupo x Seleção
        db.execSQL(GrupoSelecaoDML.getInsertBrasilGrupoA()); // NOVO DML
        db.execSQL(GrupoSelecaoDML.getInsertPortugalGrupoA()); // NOVO DML
        db.execSQL(GrupoSelecaoDML.getInsertArgentinaGrupoB()); // NOVO DML
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + ConfiguracaoDDL.TABELA_CONFIGURACAO);
        db.execSQL("DROP TABLE IF EXISTS " + GrupoSelecaoDDL.TABELA_GRUPO_SELECAO); // DROP DA NOVA TABELA PRIMEIRO (Foreign Keys)
        db.execSQL("DROP TABLE IF EXISTS " + SelecaoDDL.TABELA_SELECAO);
        db.execSQL("DROP TABLE IF EXISTS " + GrupoDDL.TABELA_GRUPO);
        onCreate(db);
    }
}