package br.edu.biblioteca.repository;

import br.edu.biblioteca.model.Livro;
import br.edu.biblioteca.model.TipoUsuario;
import br.edu.biblioteca.model.Usuario;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

class H2PersistenceTest {
    @TempDir Path temporaryDirectory;

    @Test
    void keepsBooksAndUsersAfterRepositoriesAreReopened() throws Exception {
        Path databaseFile = temporaryDirectory.resolve("biblioteca");
        var firstRepository = new H2LibraryRepository(new H2Database(databaseFile));
        var user = firstRepository.createUser(new Usuario(0, "Ana", "ana@example.com", "pbkdf2$test",
                "contato", 20, TipoUsuario.ESTUDANTE, "Letras"));
        var book = firstRepository.createBook(new Livro(0, "Livro", "Autor", "Editora", "1ª",
                "Literatura", 2020, 100, true));

        var reopenedRepository = new H2LibraryRepository(new H2Database(databaseFile));

        assertEquals(user, reopenedRepository.findUserById(user.id()).orElseThrow());
        assertEquals(book, reopenedRepository.findBookById(book.id()).orElseThrow());
    }
}
