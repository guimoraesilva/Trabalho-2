package com.example.trabalho2;

public class Demanda {
    private String titulo;
    private String descricao;
    private String local;
    private String data;
    private String estado;
    private String imagem;
    public Demanda(){}
    public Demanda(String titulo, String descricao, String local, String data, String estado, String imagem){
        this.titulo = titulo;
        this.descricao = descricao;
        this.local = local;
        this.data = data;
        this.estado = estado;
        this.imagem = imagem;
    }
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) { this.data = data; }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    public String getImagem() {return imagem;}
    public void setImagem(String imagem){this.imagem = imagem;}
}
