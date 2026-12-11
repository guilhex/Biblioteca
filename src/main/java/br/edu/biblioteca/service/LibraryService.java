package br.edu.biblioteca.service;

import br.edu.biblioteca.model.Emprestimo;
import br.edu.biblioteca.model.Livro;
import br.edu.biblioteca.model.Reserva;
import br.edu.biblioteca.model.TipoUsuario;
import br.edu.biblioteca.model.Usuario;
import br.edu.biblioteca.repository.LibraryRepository;
import br.edu.biblioteca.security.PasswordHasher;

import java.io.IOException;
import java.time.Year;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public final class LibraryService {
    private final LibraryRepository repository;
    private final PasswordHasher passwordHasher;

    public LibraryService(LibraryRepository repository, PasswordHasher passwordHasher) {
        this.repository = repository;
        this.passwordHasher = passwordHasher;
    }

    public Usuario registerUser(String name, String email, String password, String phone, int age,
                                TipoUsuario type, String detail) throws IOException {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Informe o nome do usuário.");
        String normalizedEmail = email == null ? "" : email.trim().toLowerCase(Locale.ROOT);
        if (!normalizedEmail.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$"))
            throw new IllegalArgumentException("Informe um e-mail válido.");
        if (password == null || password.length() < 8)
            throw new IllegalArgumentException("A senha precisa ter pelo menos 8 caracteres.");
        if (phone == null || phone.isBlank()) throw new IllegalArgumentException("Informe um telefone ou contato.");
        if (age < 0 || age > 120) throw new IllegalArgumentException("Informe uma idade entre 0 e 120.");
        if (type == null) throw new IllegalArgumentException("Selecione o tipo de usuário.");
        if (repository.findUserByEmail(normalizedEmail).isPresent())
            throw new IllegalArgumentException("Este e-mail já está cadastrado.");
        return repository.createUser(new Usuario(0, name.trim(), normalizedEmail, passwordHasher.hash(password),
                phone.trim(), age, type, detail == null ? "" : detail.trim()));
    }

    public Optional<Usuario> login(String email, String password) throws IOException {
        if (password == null) return Optional.empty();
        Optional<Usuario> found = repository.findUserByEmail(email == null ? "" : email.trim());
        if (found.isEmpty() || !passwordHasher.verify(password, found.get().passwordHash())) return Optional.empty();
        return found;
    }

    public Livro registerBook(String title, String author, String publisher, String edition,
                              String area, int year, int pages) throws IOException {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Informe o título do livro.");
        if (author == null || author.isBlank()) throw new IllegalArgumentException("Informe o autor.");
        if (publisher == null || publisher.isBlank()) throw new IllegalArgumentException("Informe a editora.");
        if (edition == null || edition.isBlank()) throw new IllegalArgumentException("Informe a edição.");
        if (area == null || area.isBlank()) throw new IllegalArgumentException("Informe a área ou categoria.");
        if (year < 1 || year > Year.now().getValue() + 1) throw new IllegalArgumentException("Informe um ano de publicação válido.");
        if (pages < 1) throw new IllegalArgumentException("O número de páginas precisa ser maior que zero.");
        return repository.createBook(new Livro(0, title.trim(), author.trim(), publisher.trim(), edition.trim(),
                area.trim(), year, pages, true));
    }

    public void deleteBook(int id) throws IOException { repository.deleteBook(id); }
    public Emprestimo borrowBook(int bookId, int userId) throws IOException { return repository.borrowBook(bookId, userId); }
    public Emprestimo returnLoan(int loanId) throws IOException { return repository.returnLoan(loanId); }
    public Reserva reserveBook(int bookId, int userId) throws IOException { return repository.reserveBook(bookId, userId); }
    public List<Livro> books() throws IOException { return repository.findBooks(); }
    public List<Usuario> users() throws IOException { return repository.findUsers(); }
    public List<Emprestimo> loans() throws IOException { return repository.findLoans(); }
    public List<Emprestimo> loansForUser(int userId) throws IOException { return repository.findLoansByUser(userId); }
    public List<Reserva> reservations() throws IOException { return repository.findReservations(); }
    public List<Reserva> reservationsForUser(int userId) throws IOException { return repository.findReservationsByUser(userId); }
    public Usuario user(int id) throws IOException { return repository.findUserById(id).orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado.")); }
}
