package com.example.appcopadomundo.database;

public class GrupoSelecaoPojo {
    private int idGrupo;
    private int idSelecao;
    private int pontos;

    // Objeto aninhado para facilitar na hora de mostrar o nome da equipa na tela
    private SelecaoPojo selecao;

    public GrupoSelecaoPojo() {}

    public int getIdGrupo() { return idGrupo; }
    public void setIdGrupo(int idGrupo) { this.idGrupo = idGrupo; }

    public int getIdSelecao() { return idSelecao; }
    public void setIdSelecao(int idSelecao) { this.idSelecao = idSelecao; }

    public int getPontos() { return pontos; }
    public void setPontos(int pontos) { this.pontos = pontos; }

    public SelecaoPojo getSelecao() { return selecao; }
    public void setSelecao(SelecaoPojo selecao) { this.selecao = selecao; }
}