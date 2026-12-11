package br.edu.biblioteca.model;

import java.time.LocalDate;

public record Emprestimo(int id, int livroId, int usuarioId, String tituloLivro, String nomeUsuario,
                         LocalDate dataEmprestimo, LocalDate dataPrevistaDevolucao, LocalDate dataDevolucao) {
    public boolean ativo() { return dataDevolucao == null; }
}
