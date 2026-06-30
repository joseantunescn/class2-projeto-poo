package cotiinformatica.entities;

import java.util.UUID;

public class Pessoa {

    private UUID id;
    private String nome;
    private String email;
    private String cpf;

    public Pessoa() {

        id = UUID.randomUUID();

    }

    public void setId(UUID id) {
        this.id = id;
    }
    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getCpf() {
        return cpf;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
