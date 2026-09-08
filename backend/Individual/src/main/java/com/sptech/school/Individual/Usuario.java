package com.sptech.school.Individual;


import java.time.LocalDate;

public class Usuario {
    private Integer id;
    private String nome;
    private String email;
    private String senha;
    private LocalDate dataNascimento;
    private String jogoFavorito;
    private String personagemFavorito;
    private String musicaFavorita;


    // Construtores


    public Usuario() {
    }

    public Usuario(Integer id, String nome, String email, String senha, LocalDate dataNascimento, String jogoFavorito, String personagemFavorito, String musicaFavorita) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.dataNascimento = dataNascimento;
        this.jogoFavorito = jogoFavorito;
        this.personagemFavorito = personagemFavorito;
        this.musicaFavorita = musicaFavorita;
    }

    // Getters e Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getJogoFavorito() {
        return jogoFavorito;
    }

    public void setJogoFavorito(String jogoFavorito) {
        this.jogoFavorito = jogoFavorito;
    }

    public String getPersonagemFavorito() {
        return personagemFavorito;
    }

    public void setPersonagemFavorito(String personagemFavorito) {
        this.personagemFavorito = personagemFavorito;
    }

    public String getMusicaFavorita() {
        return musicaFavorita;
    }

    public void setMusicaFavorita(String musicaFavorita) {
        this.musicaFavorita = musicaFavorita;
    }
}