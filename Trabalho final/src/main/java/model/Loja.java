package model;

import java.sql.Timestamp;

public class Loja {
    private int id;
    private int usuarioId;
    private String nome;
    private String descricao;
    private String fotoPerfil;
    private boolean ativo = true;
    private Timestamp criadoEm;
    private int qtdReceitas;

    public Loja() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getFotoPerfil() {
        return fotoPerfil;
    }

    public void setFotoPerfil(String fotoPerfil) {
        this.fotoPerfil = fotoPerfil;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public Timestamp getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(Timestamp criadoEm) {
        this.criadoEm = criadoEm;
    }

    public int getQtdReceitas() {
        return qtdReceitas;
    }

    public void setQtdReceitas(int qtdReceitas) {
        this.qtdReceitas = qtdReceitas;
    }
}
