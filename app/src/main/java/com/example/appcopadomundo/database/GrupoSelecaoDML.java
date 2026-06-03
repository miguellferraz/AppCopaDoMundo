package com.example.appcopadomundo.database;

public class GrupoSelecaoDML {
    public static String getInsertBrasilGrupoA() {
        // Brasil (id 1) no Grupo A (id 1) com 3 pontos
        return "INSERT INTO " + GrupoSelecaoDDL.TABELA_GRUPO_SELECAO + " (id_grupo, id_selecao, pontos) VALUES (1, 1, 3);";
    }

    public static String getInsertPortugalGrupoA() {
        // Portugal (id 2) no Grupo A (id 1) com 1 ponto
        return "INSERT INTO " + GrupoSelecaoDDL.TABELA_GRUPO_SELECAO + " (id_grupo, id_selecao, pontos) VALUES (1, 2, 1);";
    }

    public static String getInsertArgentinaGrupoB() {
        // Argentina (id 3) no Grupo B (id 2) com 0 pontos
        return "INSERT INTO " + GrupoSelecaoDDL.TABELA_GRUPO_SELECAO + " (id_grupo, id_selecao, pontos) VALUES (2, 3, 0);";
    }
}