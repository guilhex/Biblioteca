package br.edu.biblioteca.model;

public record Livro(int id, String titulo, String autor, String editora, String edicao,
                    String area, int ano, int numeroPaginas, boolean disponivel) implements Obra { }
