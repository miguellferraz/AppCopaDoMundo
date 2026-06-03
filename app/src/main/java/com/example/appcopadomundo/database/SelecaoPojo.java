package com.example.appcopadomundo.database;

public class SelecaoPojo {
    private int id;
    private String nome;
    private CodigoSelecaoEnum codigo;

    public SelecaoPojo() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public CodigoSelecaoEnum getCodigo() { return codigo; }
    public void setCodigo(CodigoSelecaoEnum codigo) { this.codigo = codigo; }
}