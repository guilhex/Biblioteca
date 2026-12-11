package br.edu.biblioteca.model;

public record Fotografia(String titulo, String autor, String identificador, String localArquivo) implements Obra { }
