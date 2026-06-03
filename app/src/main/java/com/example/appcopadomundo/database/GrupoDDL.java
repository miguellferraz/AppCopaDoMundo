package com.example.appcopadomundo.database;

public class GrupoDDL {
    public static final String TABELA_GRUPO = "Grupo";
    public static final String COLUNA_ID = "id";
    public static final String COLUNA_NOME = "nome";

    public static String getCreateTable() {
        return "CREATE TABLE " + TABELA_GRUPO + " (" +
                COLUNA_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUNA_NOME + " TEXT NOT NULL);";
    }
}