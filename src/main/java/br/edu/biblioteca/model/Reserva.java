package br.edu.biblioteca.model;

import java.time.LocalDate;

public record Reserva(int id, int livroId, int usuarioId, String tituloLivro, String nomeUsuario,
                      LocalDate dataReserva, Status status) {
    public enum Status { AGUARDANDO, ATENDIDA, CANCELADA }
}
