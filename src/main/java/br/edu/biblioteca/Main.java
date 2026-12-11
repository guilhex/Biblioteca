package br.edu.biblioteca;

import br.edu.biblioteca.cli.ConsoleApp;
import br.edu.biblioteca.repository.H2Database;
import br.edu.biblioteca.repository.H2LibraryRepository;
import br.edu.biblioteca.security.PasswordHasher;
import br.edu.biblioteca.service.LibraryService;

import java.nio.file.Path;
import java.util.Scanner;

public final class Main {
    private Main() { }

    public static void main(String[] args) {
        Path databaseFile = args.length > 0 ? Path.of(args[0]).resolve("biblioteca") : Path.of("data", "biblioteca");
        try (Scanner input = new Scanner(System.in)) {
            H2Database database = new H2Database(databaseFile);
            LibraryService service = new LibraryService(new H2LibraryRepository(database), new PasswordHasher());
            new ConsoleApp(input, service, System.getenv("BIBLIOTECA_STAFF_PASSWORD")).run();
        } catch (Exception exception) {
            System.err.println("Não foi possível iniciar a biblioteca: " + exception.getMessage());
        }
    }
}
