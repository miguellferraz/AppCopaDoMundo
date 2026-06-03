package com.example.appcopadomundo.database;

public class ConfiguracaoDDL {
    public static final String TABELA_CONFIGURACAO = "Configuracao";
    public static final String COLUNA_ID = "id";
    public static final String COLUNA_IDIOMA = "idioma";

    public static String getCreateTable() {
        return "CREATE TABLE " + TABELA_CONFIGURACAO + " (" +
                COLUNA_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUNA_IDIOMA + " TEXT NOT NULL);";
    }
}