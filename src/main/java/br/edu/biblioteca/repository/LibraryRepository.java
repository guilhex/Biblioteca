package br.edu.biblioteca.repository;

import br.edu.biblioteca.model.Emprestimo;
import br.edu.biblioteca.model.Livro;
import br.edu.biblioteca.model.Reserva;
import br.edu.biblioteca.model.Usuario;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

public interface LibraryRepository {
    Usuario createUser(Usuario usuario) throws IOException;
    Optional<Usuario> findUserById(int id) throws IOException;
    Optional<Usuario> findUserByEmail(String email) throws IOException;
    List<Usuario> findUsers() throws IOException;
    Livro createBook(Livro livro) throws IOException;
    Optional<Livro> findBookById(int id) throws IOException;
    List<Livro> findBooks() throws IOException;
    void deleteBook(int id) throws IOException;
    Emprestimo borrowBook(int bookId, int userId) throws IOException;
    Emprestimo returnLoan(int loanId) throws IOException;
    List<Emprestimo> findLoans() throws IOException;
    List<Emprestimo> findLoansByUser(int userId) throws IOException;
    Reserva reserveBook(int bookId, int userId) throws IOException;
    List<Reserva> findReservations() throws IOException;
    List<Reserva> findReservationsByUser(int userId) throws IOException;
}
