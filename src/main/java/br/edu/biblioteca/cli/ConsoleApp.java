package br.edu.biblioteca.cli;

import br.edu.biblioteca.model.Emprestimo;
import br.edu.biblioteca.model.Livro;
import br.edu.biblioteca.model.Reserva;
import br.edu.biblioteca.model.TipoUsuario;
import br.edu.biblioteca.model.Usuario;
import br.edu.biblioteca.service.LibraryService;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public final class ConsoleApp {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private final Scanner input;
    private final LibraryService service;
    private final String staffPassword;

    public ConsoleApp(Scanner input, LibraryService service, String staffPassword) {
        this.input = input;
        this.service = service;
        this.staffPassword = staffPassword;
    }

    public void run() {
        boolean running = true;
        while (running) {
            System.out.println("\n=== Biblioteca ===\n1 - Equipe\n2 - Área do usuário\n0 - Sair");
            switch (readInt("Opção: ")) {
                case 1 -> staffEntry();
                case 2 -> userEntry();
                case 0 -> { running = false; System.out.println("Até logo!"); }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private void staffEntry() {
        if (staffPassword == null || staffPassword.isBlank()) {
            System.out.println("Área da equipe desativada. Configure BIBLIOTECA_STAFF_PASSWORD.");
            return;
        }
        byte[] expected = staffPassword.getBytes(StandardCharsets.UTF_8);
        byte[] supplied = readSecret("Senha da equipe: ").getBytes(StandardCharsets.UTF_8);
        if (!MessageDigest.isEqual(expected, supplied)) {
            System.out.println("Senha incorreta.");
            return;
        }
        staffMenu();
    }

    private void staffMenu() {
        while (true) {
            System.out.println("\n=== Área da equipe ===\n1 - Cadastrar livro\n2 - Listar livros\n3 - Excluir livro\n"
                    + "4 - Cadastrar usuário\n5 - Listar usuários\n6 - Registrar empréstimo\n7 - Registrar devolução\n"
                    + "8 - Consultar empréstimos\n9 - Consultar reservas\n0 - Voltar");
            switch (readInt("Opção: ")) {
                case 1 -> registerBook();
                case 2 -> showBooks();
                case 3 -> deleteBook();
                case 4 -> registerUser();
                case 5 -> showUsers();
                case 6 -> borrowBook(null);
                case 7 -> returnLoan();
                case 8 -> showLoans(serviceCall(service::loans));
                case 9 -> showReservations(serviceCall(service::reservations));
                case 0 -> { return; }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private void userEntry() {
        try {
            var authenticated = service.login(readLine("E-mail: "), readSecret("Senha: "));
            if (authenticated.isEmpty()) {
                System.out.println("E-mail ou senha incorretos.");
                return;
            }
            Usuario user = authenticated.get();
            System.out.println("Olá, " + user.nome() + ".");
            userMenu(user);
        } catch (IOException exception) { showError(exception); }
    }

    private void userMenu(Usuario user) {
        while (true) {
            System.out.println("\n=== Área do usuário ===\n1 - Consultar livros\n2 - Solicitar empréstimo\n"
                    + "3 - Reservar livro indisponível\n4 - Meus empréstimos\n5 - Minhas reservas\n0 - Voltar");
            switch (readInt("Opção: ")) {
                case 1 -> showBooks();
                case 2 -> borrowBook(user.id());
                case 3 -> reserveBook(user.id());
                case 4 -> showLoans(serviceCall(() -> service.loansForUser(user.id())));
                case 5 -> showReservations(serviceCall(() -> service.reservationsForUser(user.id())));
                case 0 -> { return; }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private void registerBook() {
        try {
            Livro book = service.registerBook(readLine("Título: "), readLine("Autor: "), readLine("Editora: "),
                    readLine("Edição: "), readLine("Área/categoria: "), readInt("Ano de publicação: "),
                    readInt("Número de páginas: "));
            System.out.println("Livro cadastrado com ID " + book.id() + ".");
        } catch (IOException | IllegalArgumentException exception) { showError(exception); }
    }

    private void registerUser() {
        try {
            String name = readLine("Nome: ");
            String email = readLine("E-mail: ");
            String password = readSecret("Senha (mínimo 8 caracteres): ");
            String phone = readLine("Telefone/contato: ");
            int age = readInt("Idade: ");
            System.out.println("1 - Estudante\n2 - Professor\n3 - Funcionário");
            TipoUsuario type = TipoUsuario.fromCode(readInt("Tipo: "));
            String detail = switch (type) {
                case ESTUDANTE -> readLine("Curso/turma: ");
                case PROFESSOR -> readLine("Área: ");
                case FUNCIONARIO -> readLine("Cargo: ");
            };
            Usuario user = service.registerUser(name, email, password, phone, age, type, detail);
            System.out.println("Usuário cadastrado com ID " + user.id() + ".");
        } catch (IOException | IllegalArgumentException exception) { showError(exception); }
    }

    private void deleteBook() {
        try {
            service.deleteBook(readInt("ID do livro: "));
            System.out.println("Livro excluído.");
        } catch (IOException | IllegalArgumentException exception) { showError(exception); }
    }

    private void borrowBook(Integer currentUserId) {
        try {
            int userId = currentUserId == null ? readInt("ID do usuário: ") : currentUserId;
            Emprestimo loan = service.borrowBook(readInt("ID do livro: "), userId);
            System.out.println("Empréstimo " + loan.id() + " registrado para " + loan.nomeUsuario()
                    + ". Devolução prevista: " + DATE_FORMAT.format(loan.dataPrevistaDevolucao()) + ".");
        } catch (IOException | IllegalArgumentException exception) { showError(exception); }
    }

    private void reserveBook(Integer currentUserId) {
        try {
            int userId = currentUserId == null ? readInt("ID do usuário: ") : currentUserId;
            Reserva reservation = service.reserveBook(readInt("ID do livro: "), userId);
            System.out.println("Reserva " + reservation.id() + " registrada. Status: " + reservation.status() + ".");
        } catch (IOException | IllegalArgumentException exception) { showError(exception); }
    }

    private void returnLoan() {
        try {
            Emprestimo loan = service.returnLoan(readInt("ID do empréstimo: "));
            System.out.println("Devolução de " + loan.tituloLivro() + " registrada.");
        } catch (IOException | IllegalArgumentException exception) { showError(exception); }
    }

    private void showBooks() {
        List<Livro> books = serviceCall(service::books);
        if (books == null) return;
        if (books.isEmpty()) { System.out.println("Nenhum livro cadastrado."); return; }
        books.forEach(book -> System.out.printf("ID %d | %s | %s | %s | %s%n", book.id(), book.titulo(), book.autor(),
                book.area(), book.disponivel() ? "Disponível" : "Emprestado"));
    }

    private void showUsers() {
        List<Usuario> users = serviceCall(service::users);
        if (users == null) return;
        if (users.isEmpty()) { System.out.println("Nenhum usuário cadastrado."); return; }
        users.forEach(user -> System.out.printf("ID %d | %s | %s | %s | %s%n", user.id(), user.nome(),
                user.tipo().descricao(), user.telefone(), user.detalhe()));
    }

    private static void showLoans(List<Emprestimo> loans) {
        if (loans == null) return;
        if (loans.isEmpty()) { System.out.println("Nenhum empréstimo encontrado."); return; }
        loans.forEach(loan -> System.out.printf("ID %d | %s | %s | emprestado em %s | vence em %s | %s%n",
                loan.id(), loan.tituloLivro(), loan.nomeUsuario(), DATE_FORMAT.format(loan.dataEmprestimo()),
                DATE_FORMAT.format(loan.dataPrevistaDevolucao()), loan.ativo() ? "Em aberto" : "Devolvido"));
    }

    private static void showReservations(List<Reserva> reservations) {
        if (reservations == null) return;
        if (reservations.isEmpty()) { System.out.println("Nenhuma reserva encontrada."); return; }
        reservations.forEach(reservation -> System.out.printf("ID %d | %s | %s | %s | %s%n", reservation.id(),
                reservation.tituloLivro(), reservation.nomeUsuario(), DATE_FORMAT.format(reservation.dataReserva()), reservation.status()));
    }

    private <T> T serviceCall(IoSupplier<T> operation) {
        try { return operation.get(); }
        catch (IOException exception) { showError(exception); return null; }
    }

    private int readInt(String prompt) {
        while (true) {
            try { return Integer.parseInt(readLine(prompt)); }
            catch (NumberFormatException exception) { System.out.println("Digite um número inteiro válido."); }
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    private String readSecret(String prompt) {
        System.out.print(prompt);
        return input.nextLine();
    }

    private static void showError(Exception exception) {
        String message = exception.getMessage();
        System.out.println(message == null || message.isBlank() ? "Não foi possível concluir a operação." : message);
    }

    @FunctionalInterface private interface IoSupplier<T> { T get() throws IOException; }
}
