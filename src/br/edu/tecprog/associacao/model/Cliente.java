package br.edu.tecprog.associacao.model;

public class Cliente {
    private String nome;
    private String email;

    public Cliente(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    // Getters para exibição, se necessário
    public String getNome() { return nome; }
    public String getEmail() { return email; }
}