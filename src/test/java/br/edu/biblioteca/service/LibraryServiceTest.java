package br.edu.biblioteca.service;

import br.edu.biblioteca.model.TipoUsuario;
import br.edu.biblioteca.model.Reserva;
import br.edu.biblioteca.repository.H2Database;
import br.edu.biblioteca.repository.H2LibraryRepository;
import br.edu.biblioteca.security.PasswordHasher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class LibraryServiceTest {
    @TempDir Path temporaryDirectory;
    private LibraryService service;

    @BeforeEach
    void setUp() throws Exception {
        service = new LibraryService(new H2LibraryRepository(new H2Database(temporaryDirectory.resolve("biblioteca"))), new PasswordHasher());
    }

    @Test
    void registersUsersAndBooksWithValidation() throws Exception {
        var user = service.registerUser("Ana", "ana@example.com", "senha segura 123", "(11) 99999-0000", 20, TipoUsuario.ESTUDANTE, "Letras");
        var book = service.registerBook("Dom Casmurro", "Machado de Assis", "Garnier", "1ª", "Romance", 1899, 256);

        assertTrue(user.id() > 0);
        assertTrue(book.id() > 0);
        assertTrue(service.login("ANA@example.com", "senha segura 123").isPresent());
        assertTrue(service.login("ana@example.com", "senha errada").isEmpty());
        assertThrows(IllegalArgumentException.class,
                () -> service.registerUser("Outra Ana", "ANA@example.com", "outra senha 123", "contato", 20, TipoUsuario.ESTUDANTE, ""));
        assertThrows(IllegalArgumentException.class,
                () -> service.registerBook(" ", "Autor", "Editora", "1ª", "Romance", 2020, 100));
    }

    @Test
    void lendsOnlyAvailableBooksAndMakesThemAvailableAfterReturn() throws Exception {
        var user = service.registerUser("Ana", "ana@example.com", "senha segura 123", "contato", 20, TipoUsuario.ESTUDANTE, "Letras");
        var book = service.registerBook("Livro", "Autor", "Editora", "1ª", "Literatura", 2020, 100);

        var loan = service.borrowBook(book.id(), user.id());

        assertTrue(loan.ativo());
        assertFalse(service.books().get(0).disponivel());
        assertThrows(IllegalArgumentException.class, () -> service.borrowBook(book.id(), user.id()));
        assertFalse(service.returnLoan(loan.id()).ativo());
        assertTrue(service.books().get(0).disponivel());
    }

    @Test
    void reservesBooksOnlyWhenTheyAreOnLoan() throws Exception {
        var firstUser = service.registerUser("Ana", "ana@example.com", "senha segura 123", "contato 1", 20, TipoUsuario.ESTUDANTE, "Letras");
        var secondUser = service.registerUser("Bia", "bia@example.com", "senha segura 456", "contato 2", 21, TipoUsuario.PROFESSOR, "História");
        var book = service.registerBook("Livro", "Autor", "Editora", "1ª", "Literatura", 2020, 100);

        assertThrows(IllegalArgumentException.class, () -> service.reserveBook(book.id(), secondUser.id()));
        var firstLoan = service.borrowBook(book.id(), firstUser.id());
        var reservation = service.reserveBook(book.id(), secondUser.id());

        assertEquals(Reserva.Status.AGUARDANDO, reservation.status());
        assertEquals(1, service.reservationsForUser(secondUser.id()).size());
        service.returnLoan(firstLoan.id());
        assertThrows(IllegalArgumentException.class, () -> service.borrowBook(book.id(), firstUser.id()));
        service.borrowBook(book.id(), secondUser.id());
        assertEquals(Reserva.Status.ATENDIDA, service.reservationsForUser(secondUser.id()).get(0).status());
    }
}
