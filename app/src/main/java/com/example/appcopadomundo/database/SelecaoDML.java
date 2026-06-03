package com.example.appcopadomundo.database;

public class SelecaoDML {
    // Retorna comandos SQL para inserir as seleções iniciais
    public static String getInsertBrasil() {
        return "INSERT INTO " + SelecaoDDL.TABELA_SELECAO + " (" + SelecaoDDL.COLUNA_NOME + ", " + SelecaoDDL.COLUNA_CODIGO + ") VALUES ('Brasil', 'BRA');";
    }
    public static String getInsertPortugal() {
        return "INSERT INTO " + SelecaoDDL.TABELA_SELECAO + " (" + SelecaoDDL.COLUNA_NOME + ", " + SelecaoDDL.COLUNA_CODIGO + ") VALUES ('Portugal', 'POR');";
    }
    public static String getInsertArgentina() {
        return "INSERT INTO " + SelecaoDDL.TABELA_SELECAO + " (" + SelecaoDDL.COLUNA_NOME + ", " + SelecaoDDL.COLUNA_CODIGO + ") VALUES ('Argentina', 'ARG');";
    }
}