package com.example.appcopadomundo.database;

public class SelecaoDDL {
    public static final String TABELA_SELECAO = "Selecao";
    public static final String COLUNA_ID = "id";
    public static final String COLUNA_NOME = "nome";
    public static final String COLUNA_CODIGO = "codigo_estadio_enum"; // Usando a nomenclatura do professor

    public static String getCreateTable() {
        return "CREATE TABLE " + TABELA_SELECAO + " (" +
                COLUNA_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUNA_NOME + " TEXT NOT NULL, " +
                COLUNA_CODIGO + " TEXT NOT NULL);";
    }
}