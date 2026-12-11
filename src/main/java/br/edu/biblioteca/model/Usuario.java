package br.edu.biblioteca.model;

public record Usuario(int id, String nome, String email, String passwordHash, String telefone,
                      int idade, TipoUsuario tipo, String detalhe) { }
