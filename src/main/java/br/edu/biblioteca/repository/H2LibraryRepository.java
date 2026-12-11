package br.edu.biblioteca.repository;

import br.edu.biblioteca.model.Emprestimo;
import br.edu.biblioteca.model.Livro;
import br.edu.biblioteca.model.Reserva;
import br.edu.biblioteca.model.Reserva.Status;
import br.edu.biblioteca.model.TipoUsuario;
import br.edu.biblioteca.model.Usuario;

import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class H2LibraryRepository implements LibraryRepository {
    private final H2Database database;
    public H2LibraryRepository(H2Database database) { this.database = database; }

    @Override
    public Usuario createUser(Usuario user) throws IOException {
        String sql = "INSERT INTO users(name, email, password_hash, phone, age, user_type, detail) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (var connection = database.connect(); var statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, user.nome());
            statement.setString(2, user.email());
            statement.setString(3, user.passwordHash());
            statement.setString(4, user.telefone());
            statement.setInt(5, user.idade());
            statement.setString(6, user.tipo().name());
            statement.setString(7, user.detalhe());
            statement.executeUpdate();
            try (var keys = statement.getGeneratedKeys()) {
                if (!keys.next()) throw new SQLException("O banco não retornou o ID do usuário.");
                return new Usuario(keys.getInt(1), user.nome(), user.email(), user.passwordHash(), user.telefone(),
                        user.idade(), user.tipo(), user.detalhe());
            }
        } catch (SQLException exception) { throw new IOException("Não foi possível cadastrar o usuário.", exception); }
    }

    @Override public Optional<Usuario> findUserById(int id) throws IOException {
        try (var connection = database.connect(); var statement = connection.prepareStatement("SELECT * FROM users WHERE id = ?")) {
            statement.setInt(1, id);
            try (var result = statement.executeQuery()) { return result.next() ? Optional.of(readUser(result)) : Optional.empty(); }
        } catch (SQLException exception) { throw new IOException("Não foi possível consultar o usuário.", exception); }
    }

    @Override public Optional<Usuario> findUserByEmail(String email) throws IOException {
        try (var connection = database.connect(); var statement = connection.prepareStatement("SELECT * FROM users WHERE LOWER(email) = LOWER(?)")) {
            statement.setString(1, email);
            try (var result = statement.executeQuery()) { return result.next() ? Optional.of(readUser(result)) : Optional.empty(); }
        } catch (SQLException exception) { throw new IOException("Não foi possível consultar o usuário.", exception); }
    }

    @Override public List<Usuario> findUsers() throws IOException {
        List<Usuario> users = new ArrayList<>();
        try (var connection = database.connect(); var statement = connection.createStatement();
             var result = statement.executeQuery("SELECT * FROM users ORDER BY name, id")) {
            while (result.next()) users.add(readUser(result));
            return users;
        } catch (SQLException exception) { throw new IOException("Não foi possível listar os usuários.", exception); }
    }

    @Override public Livro createBook(Livro book) throws IOException {
        String sql = "INSERT INTO books(title, author, publisher, edition, area, publication_year, page_count, available) VALUES (?, ?, ?, ?, ?, ?, ?, TRUE)";
        try (var connection = database.connect(); var statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, book.titulo());
            statement.setString(2, book.autor());
            statement.setString(3, book.editora());
            statement.setString(4, book.edicao());
            statement.setString(5, book.area());
            statement.setInt(6, book.ano());
            statement.setInt(7, book.numeroPaginas());
            statement.executeUpdate();
            try (var keys = statement.getGeneratedKeys()) {
                if (!keys.next()) throw new SQLException("O banco não retornou o ID do livro.");
                return new Livro(keys.getInt(1), book.titulo(), book.autor(), book.editora(), book.edicao(),
                        book.area(), book.ano(), book.numeroPaginas(), true);
            }
        } catch (SQLException exception) { throw new IOException("Não foi possível cadastrar o livro.", exception); }
    }

    @Override public Optional<Livro> findBookById(int id) throws IOException {
        try (var connection = database.connect(); var statement = connection.prepareStatement("SELECT * FROM books WHERE id = ?")) {
            statement.setInt(1, id);
            try (var result = statement.executeQuery()) { return result.next() ? Optional.of(readBook(result)) : Optional.empty(); }
        } catch (SQLException exception) { throw new IOException("Não foi possível consultar o livro.", exception); }
    }

    @Override public List<Livro> findBooks() throws IOException {
        List<Livro> books = new ArrayList<>();
        try (var connection = database.connect(); var statement = connection.createStatement();
             var result = statement.executeQuery("SELECT * FROM books ORDER BY title, id")) {
            while (result.next()) books.add(readBook(result));
            return books;
        } catch (SQLException exception) { throw new IOException("Não foi possível listar os livros.", exception); }
    }

    @Override public void deleteBook(int id) throws IOException {
        try (var connection = database.connect(); var statement = connection.prepareStatement("DELETE FROM books WHERE id = ?")) {
            statement.setInt(1, id);
            if (statement.executeUpdate() == 0) throw new IOException("Livro não encontrado.");
        } catch (SQLException exception) {
            throw new IOException("O livro não pode ser excluído: ele pode ter empréstimos ou reservas no histórico.", exception);
        }
    }

    @Override public Emprestimo borrowBook(int bookId, int userId) throws IOException {
        LocalDate loanDate = LocalDate.now();
        LocalDate dueDate = loanDate.plusDays(14);
        String sql = "INSERT INTO loans(book_id, user_id, loan_date, due_date) VALUES (?, ?, ?, ?)";
        try (Connection connection = database.connect()) {
            connection.setAutoCommit(false);
            try {
                boolean available;
                String title;
                try (var check = connection.prepareStatement("SELECT title, available FROM books WHERE id = ? FOR UPDATE")) {
                    check.setInt(1, bookId);
                    try (var result = check.executeQuery()) {
                        if (!result.next()) throw new IllegalArgumentException("Livro não encontrado.");
                        title = result.getString("title");
                        available = result.getBoolean("available");
                    }
                }
                if (!available) throw new IllegalArgumentException("Este livro já está emprestado. Faça uma reserva.");
                Integer waitingReservationId = null;
                int reservedForUserId = -1;
                try (var queue = connection.prepareStatement("SELECT id, user_id FROM reservations "
                        + "WHERE book_id = ? AND status = ? ORDER BY reservation_date, id FETCH FIRST ROW ONLY")) {
                    queue.setInt(1, bookId);
                    queue.setString(2, Status.AGUARDANDO.name());
                    try (var result = queue.executeQuery()) {
                        if (result.next()) {
                            waitingReservationId = result.getInt("id");
                            reservedForUserId = result.getInt("user_id");
                        }
                    }
                }
                if (waitingReservationId != null && reservedForUserId != userId)
                    throw new IllegalArgumentException("Este livro está reservado para o usuário " + reservedForUserId + ".");
                String userName;
                try (var check = connection.prepareStatement("SELECT name FROM users WHERE id = ?")) {
                    check.setInt(1, userId);
                    try (var result = check.executeQuery()) {
                        if (!result.next()) throw new IllegalArgumentException("Usuário não encontrado.");
                        userName = result.getString(1);
                    }
                }
                int loanId;
                try (var insert = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    insert.setInt(1, bookId);
                    insert.setInt(2, userId);
                    insert.setDate(3, Date.valueOf(loanDate));
                    insert.setDate(4, Date.valueOf(dueDate));
                    insert.executeUpdate();
                    try (var keys = insert.getGeneratedKeys()) {
                        if (!keys.next()) throw new SQLException("O banco não retornou o ID do empréstimo.");
                        loanId = keys.getInt(1);
                    }
                }
                try (var update = connection.prepareStatement("UPDATE books SET available = FALSE WHERE id = ?")) {
                    update.setInt(1, bookId);
                    update.executeUpdate();
                }
                if (waitingReservationId != null) {
                    try (var updateReservation = connection.prepareStatement("UPDATE reservations SET status = ? WHERE id = ?")) {
                        updateReservation.setString(1, Status.ATENDIDA.name());
                        updateReservation.setInt(2, waitingReservationId);
                        updateReservation.executeUpdate();
                    }
                }
                connection.commit();
                return new Emprestimo(loanId, bookId, userId, title, userName, loanDate, dueDate, null);
            } catch (SQLException | RuntimeException exception) {
                connection.rollback();
                throw exception;
            }
        } catch (SQLException exception) { throw new IOException("Não foi possível registrar o empréstimo.", exception); }
    }

    @Override public Emprestimo returnLoan(int loanId) throws IOException {
        LocalDate returnedDate = LocalDate.now();
        try (Connection connection = database.connect()) {
            connection.setAutoCommit(false);
            try {
                int bookId;
                try (var query = connection.prepareStatement("SELECT book_id, returned_at FROM loans WHERE id = ? FOR UPDATE")) {
                    query.setInt(1, loanId);
                    try (var result = query.executeQuery()) {
                        if (!result.next()) throw new IllegalArgumentException("Empréstimo não encontrado.");
                        if (result.getDate("returned_at") != null) throw new IllegalArgumentException("Este empréstimo já foi devolvido.");
                        bookId = result.getInt("book_id");
                    }
                }
                try (var updateLoan = connection.prepareStatement("UPDATE loans SET returned_at = ? WHERE id = ?")) {
                    updateLoan.setDate(1, Date.valueOf(returnedDate));
                    updateLoan.setInt(2, loanId);
                    updateLoan.executeUpdate();
                }
                try (var updateBook = connection.prepareStatement("UPDATE books SET available = TRUE WHERE id = ?")) {
                    updateBook.setInt(1, bookId);
                    updateBook.executeUpdate();
                }
                connection.commit();
            } catch (SQLException | RuntimeException exception) {
                connection.rollback();
                throw exception;
            }
        } catch (SQLException exception) { throw new IOException("Não foi possível registrar a devolução.", exception); }
        return findLoans().stream().filter(loan -> loan.id() == loanId).findFirst()
                .orElseThrow(() -> new IOException("Empréstimo não encontrado após devolução."));
    }

    @Override public List<Emprestimo> findLoans() throws IOException {
        return queryLoans("SELECT l.*, b.title AS book_title, u.name AS user_name FROM loans l "
                + "JOIN books b ON b.id = l.book_id JOIN users u ON u.id = l.user_id ORDER BY l.id DESC", null);
    }
    @Override public List<Emprestimo> findLoansByUser(int userId) throws IOException {
        return queryLoans("SELECT l.*, b.title AS book_title, u.name AS user_name FROM loans l "
                + "JOIN books b ON b.id = l.book_id JOIN users u ON u.id = l.user_id WHERE l.user_id = ? ORDER BY l.id DESC", userId);
    }

    private List<Emprestimo> queryLoans(String sql, Integer userId) throws IOException {
        List<Emprestimo> loans = new ArrayList<>();
        try (var connection = database.connect(); var statement = connection.prepareStatement(sql)) {
            if (userId != null) statement.setInt(1, userId);
            try (var result = statement.executeQuery()) { while (result.next()) loans.add(readLoan(result)); }
            return loans;
        } catch (SQLException exception) { throw new IOException("Não foi possível consultar empréstimos.", exception); }
    }

    @Override public Reserva reserveBook(int bookId, int userId) throws IOException {
        String title;
        try (var connection = database.connect(); var check = connection.prepareStatement("SELECT title, available FROM books WHERE id = ?")) {
            check.setInt(1, bookId);
            try (var result = check.executeQuery()) {
                if (!result.next()) throw new IllegalArgumentException("Livro não encontrado.");
                if (result.getBoolean("available")) throw new IllegalArgumentException("O livro está disponível; faça um empréstimo.");
                title = result.getString("title");
            }
        } catch (SQLException exception) { throw new IOException("Não foi possível consultar o livro.", exception); }
        try (var connection = database.connect(); var check = connection.prepareStatement(
                "SELECT COUNT(*) FROM reservations WHERE book_id = ? AND user_id = ? AND status = ?")) {
            check.setInt(1, bookId);
            check.setInt(2, userId);
            check.setString(3, Status.AGUARDANDO.name());
            try (var result = check.executeQuery()) {
                result.next();
                if (result.getInt(1) > 0) throw new IllegalArgumentException("Você já tem uma reserva aguardando para este livro.");
            }
        } catch (SQLException exception) { throw new IOException("Não foi possível verificar reservas existentes.", exception); }
        String userName = findUserById(userId).orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado.")).nome();
        LocalDate today = LocalDate.now();
        try (var connection = database.connect(); var statement = connection.prepareStatement(
                "INSERT INTO reservations(book_id, user_id, reservation_date, status) VALUES (?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS)) {
            statement.setInt(1, bookId);
            statement.setInt(2, userId);
            statement.setDate(3, Date.valueOf(today));
            statement.setString(4, Status.AGUARDANDO.name());
            statement.executeUpdate();
            try (var keys = statement.getGeneratedKeys()) {
                if (!keys.next()) throw new SQLException("O banco não retornou o ID da reserva.");
                return new Reserva(keys.getInt(1), bookId, userId, title, userName, today, Status.AGUARDANDO);
            }
        } catch (SQLException exception) { throw new IOException("Não foi possível registrar a reserva.", exception); }
    }

    @Override public List<Reserva> findReservations() throws IOException {
        return queryReservations("SELECT r.*, b.title AS book_title, u.name AS user_name FROM reservations r "
                + "JOIN books b ON b.id = r.book_id JOIN users u ON u.id = r.user_id ORDER BY r.id DESC", null);
    }
    @Override public List<Reserva> findReservationsByUser(int userId) throws IOException {
        return queryReservations("SELECT r.*, b.title AS book_title, u.name AS user_name FROM reservations r "
                + "JOIN books b ON b.id = r.book_id JOIN users u ON u.id = r.user_id WHERE r.user_id = ? ORDER BY r.id DESC", userId);
    }

    private List<Reserva> queryReservations(String sql, Integer userId) throws IOException {
        List<Reserva> reservations = new ArrayList<>();
        try (var connection = database.connect(); var statement = connection.prepareStatement(sql)) {
            if (userId != null) statement.setInt(1, userId);
            try (var result = statement.executeQuery()) { while (result.next()) reservations.add(readReservation(result)); }
            return reservations;
        } catch (SQLException exception) { throw new IOException("Não foi possível consultar reservas.", exception); }
    }

    private static Usuario readUser(ResultSet result) throws SQLException {
        return new Usuario(result.getInt("id"), result.getString("name"), result.getString("email"),
                result.getString("password_hash"), result.getString("phone"), result.getInt("age"),
                TipoUsuario.valueOf(result.getString("user_type")), result.getString("detail"));
    }

    private static Livro readBook(ResultSet result) throws SQLException {
        return new Livro(result.getInt("id"), result.getString("title"), result.getString("author"),
                result.getString("publisher"), result.getString("edition"), result.getString("area"),
                result.getInt("publication_year"), result.getInt("page_count"), result.getBoolean("available"));
    }

    private static Emprestimo readLoan(ResultSet result) throws SQLException {
        return new Emprestimo(result.getInt("id"), result.getInt("book_id"), result.getInt("user_id"),
                result.getString("book_title"), result.getString("user_name"),
                result.getDate("loan_date").toLocalDate(), result.getDate("due_date").toLocalDate(),
                result.getDate("returned_at") == null ? null : result.getDate("returned_at").toLocalDate());
    }

    private static Reserva readReservation(ResultSet result) throws SQLException {
        return new Reserva(result.getInt("id"), result.getInt("book_id"), result.getInt("user_id"),
                result.getString("book_title"), result.getString("user_name"),
                result.getDate("reservation_date").toLocalDate(), Status.valueOf(result.getString("status")));
    }
}
