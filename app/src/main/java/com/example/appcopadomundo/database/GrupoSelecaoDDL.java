package com.example.appcopadomundo.database;

public class GrupoSelecaoDDL {
    public static final String TABELA_GRUPO_SELECAO = "GrupoSelecao";
    public static final String COLUNA_ID_GRUPO = "id_grupo";
    public static final String COLUNA_ID_SELECAO = "id_selecao";
    public static final String COLUNA_PONTOS = "pontos";

    public static String getCreateTable() {
        return "CREATE TABLE " + TABELA_GRUPO_SELECAO + " (" +
                COLUNA_ID_GRUPO + " INTEGER, " +
                COLUNA_ID_SELECAO + " INTEGER, " +
                COLUNA_PONTOS + " INTEGER DEFAULT 0, " +
                "FOREIGN KEY(" + COLUNA_ID_GRUPO + ") REFERENCES " + GrupoDDL.TABELA_GRUPO + "(" + GrupoDDL.COLUNA_ID + "), " +
                "FOREIGN KEY(" + COLUNA_ID_SELECAO + ") REFERENCES " + SelecaoDDL.TABELA_SELECAO + "(" + SelecaoDDL.COLUNA_ID + "), " +
                "PRIMARY KEY(" + COLUNA_ID_GRUPO + ", " + COLUNA_ID_SELECAO + "));";
    }
}