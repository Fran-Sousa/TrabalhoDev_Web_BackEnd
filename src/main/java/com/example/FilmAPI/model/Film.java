package com.example.FilmAPI.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;


@Entity
@Table(name= "Film")
public class Film {
    @Id
    @Column(name= "id")
    private String id;

    @NotBlank(message = "O nome é obrigatório.")
    @Column(name= "nome")
    private String nome;

    @Column(name= "preco")
    private Double preco;
    @Column(name= "categoria")
    private String categoria;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;

    }

    @Override
    public String toString() {
        return "Film{" +
                "id='" + id + '\'' +
                ", nome='" + nome + '\'' +
                ", preco=" + preco +
                ", categoria='" + categoria + '\'' +
                '}';
    }
}
