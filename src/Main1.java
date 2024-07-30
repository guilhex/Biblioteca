import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main1 {
    static List<Livro> livros = new ArrayList<>();
    static List<Usuario> usuarios = new ArrayList<>();
    static List<Emprestimo> emprestimos = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("Menu:");
            System.out.println("1. Cadastrar livro");
            System.out.println("2. Cadastrar usuário");
            System.out.println("3. Realizar empréstimo");
            System.out.println("4. Realizar devolução");
            System.out.println("5. Listar todos os empréstimos");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = sc.nextInt();
            sc.nextLine();  // Consumir o \n após a leitura do número

            switch (opcao) {
                case 1:
                    cadastrarLivro();
                    break;
                case 2:
                    cadastrarUsuario();
                    break;
                case 3:
                    realizarEmprestimo();
                    break;
                case 4:
                    realizarDevolucao();
                    break;
                case 5:
                    listarEmprestimos();
                    break;
                case 6:
                    System.out.println("Saindo...");
                    sc.close();
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    static void cadastrarLivro() {
        System.out.print("Digite o título do Livro: ");
        String titulo = sc.nextLine();
        System.out.print("Digite o Nome do Autor: ");
        String autor = sc.nextLine();
        System.out.print("Digite o Ano do Livro: ");
        int ano = sc.nextInt();
        sc.nextLine();  // Consumir o \n após a leitura do número
        System.out.print("Digite a Editora do Livro: ");
        String editora = sc.nextLine();
        System.out.print("Digite a Edição: ");
        String edicao = sc.nextLine();
        System.out.print("Digite a Área: ");
        String area = sc.nextLine();
        System.out.print("Digite o Número de Folhas: ");
        int numeroFolhas = sc.nextInt();
        sc.nextLine();  // Consumir o \n após a leitura do número

        livros.add(new Livro(titulo, autor, area, editora, edicao, ano, numeroFolhas));
        System.out.println("Livro cadastrado com sucesso!");
    }

    static void cadastrarUsuario() {
        System.out.print("Nome do usuário: ");
        String nome = sc.nextLine();
        System.out.print("Sexo do usuário: ");
        String sexo = sc.nextLine();
        System.out.print("Telefone do usuário: ");
        String telefone = sc.nextLine();
        System.out.print("Idade do usuário: ");
        int idade = sc.nextInt();
        sc.nextLine();  // Consumir o \n após a leitura do número

        usuarios.add(new Usuario(nome, sexo, telefone, idade));
        System.out.println("Usuário cadastrado com sucesso!");
    }

    static void realizarEmprestimo() {
        System.out.print("Título do livro para empréstimo: ");
        String tituloLivro = sc.nextLine();
        System.out.print("Nome do usuário: ");
        String nomeUsuario = sc.nextLine();

        Livro livro = encontrarLivro(tituloLivro);
        Usuario usuario = encontrarUsuario(nomeUsuario);

        if (livro != null && usuario != null) {
            if (livro.isEmprestimo()) {
                System.out.println("O livro já está emprestado.");
            } else {
                livro.setEmprestimo(true);
                String dataEmprest = LocalDate.now().toString();
                String horaEmprest = LocalTime.now().toString();
                Emprestimo emprestimo = new Emprestimo(dataEmprest, horaEmprest, livro, usuario);
                emprestimos.add(emprestimo);
                System.out.println("Empréstimo registrado: " + emprestimo);
            }
        } else {
            if (livro == null) {
                System.out.println("Livro não encontrado.");
            }
            if (usuario == null) {
                System.out.println("Usuário não encontrado.");
            }
        }
    }

    static void realizarDevolucao() {
        System.out.print("Título do livro para devolução: ");
        String tituloLivro = sc.nextLine();
        Livro livro = encontrarLivro(tituloLivro);

        if (livro != null) {
            if (!livro.isEmprestimo()) {
                System.out.println("O livro não está emprestado.");
            } else {
                boolean encontrado = false;
                for (int i = 0; i < emprestimos.size(); i++) {
                    Emprestimo emprestimo = emprestimos.get(i);
                    if (emprestimo.getLivro().getTitulo().equalsIgnoreCase(tituloLivro)) {
                        emprestimos.remove(i);
                        livro.setEmprestimo(false);
                        System.out.println("Devolução registrada: " + tituloLivro);
                        encontrado = true;
                        break;
                    }
                }
                if (!encontrado) {
                    System.out.println("Empréstimo não encontrado para o título: " + tituloLivro);
                }
            }
        } else {
            System.out.println("Livro não encontrado.");
        }
    }

    static void listarEmprestimos() {
        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum empréstimo registrado.");
        } else {
            System.out.println("Lista de empréstimos:");
            for (Emprestimo emprestimo : emprestimos) {
                System.out.println(emprestimo);
            }
        }
    }

    private static Livro encontrarLivro(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return null;
        }
        for (Livro livro : livros) {
            if (livro != null && livro.getTitulo() != null &&
                    livro.getTitulo().equalsIgnoreCase(titulo)) {
                return livro;
            }
        }
        return null;
    }

    private static Usuario encontrarUsuario(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return null;
        }
        for (Usuario usuario : usuarios) {
            if (usuario != null && usuario.getNome() != null &&
                    usuario.getNome().equalsIgnoreCase(nome)) {
                return usuario;
            }
        }
        return null;
    }
}
