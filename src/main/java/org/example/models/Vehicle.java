package org.example.models;

public class Vehicle {
    private int codigo;
    private String nome;

    public Vehicle(int codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }

    public int getCode() {
        return codigo;
    }

    public void setCode(int codigo) {
        this.codigo = codigo;
    }

    public String getName() {
        return nome;
    }

    public void setName(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "codigo=" + codigo +
                ", nome='" + nome + '\'' +
                '}';
    }
}
