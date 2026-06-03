package com.example.appcopadomundo.database;

public class GrupoDML {
    // Retorna comandos SQL para inserir os grupos iniciais (vamos criar 3 como exemplo)
    public static String getInsertGrupoA() {
        return "INSERT INTO " + GrupoDDL.TABELA_GRUPO + " (" + GrupoDDL.COLUNA_NOME + ") VALUES ('Grupo A');";
    }
    public static String getInsertGrupoB() {
        return "INSERT INTO " + GrupoDDL.TABELA_GRUPO + " (" + GrupoDDL.COLUNA_NOME + ") VALUES ('Grupo B');";
    }
    public static String getInsertGrupoC() {
        return "INSERT INTO " + GrupoDDL.TABELA_GRUPO + " (" + GrupoDDL.COLUNA_NOME + ") VALUES ('Grupo C');";
    }
}