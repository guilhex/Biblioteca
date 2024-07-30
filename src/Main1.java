import java.util.ArrayList;
import java.util.Scanner;

public class Main1 {
    static ArrayList<Livro> livros = new ArrayList<>();
    static ArrayList<Usuario> usuarios = new ArrayList<>();
    static ArrayList<String> emprestimos = new ArrayList<String>();


    public static void main(String[] args) {
        while (true) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Menu:");
            System.out.println("1. Cadastrar livro");
            System.out.println("2. Cadastrar usuário");
            System.out.println("3. Realizar empréstimo");
            System.out.println("4. Realizar devolução");
            System.out.println("5. Listar todos os empréstimos");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = sc.nextInt();
            sc.nextLine();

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
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    static void cadastrarLivro() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o título do Livro: ");
        String titulo = sc.nextLine();
        System.out.println("Digite o Nome do Autor: ");
        String autor = sc.nextLine();
        System.out.println("Digite o Ano do Livro: ");
        int ano = sc.nextInt();
        sc.nextLine();
        System.out.println("Digite a Editora do Livro: ");
        String editora = sc.nextLine();
        System.out.println("Digite a Edição: ");
        String edicao = sc.nextLine();
        System.out.println("Digite a Área: ");
        String area = sc.nextLine();
        System.out.println("Digite o Número de Folhas: ");
        int numeroFolhas = sc.nextInt();
        sc.nextLine();

        livros.add(new Livro(titulo, autor, ano, editora, edicao, area, numeroFolhas));
        System.out.println("Livro cadastrado com sucesso!");
    }

    static void cadastrarUsuario() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nome do usuário: ");
        String nome = sc.nextLine();
        System.out.print("Sexo do usuário: ");
        String sexo = sc.nextLine();
        System.out.print("Telefone do usuário: ");
        String telefone = sc.nextLine();
        System.out.print("Idade do usuário: ");
        int idade = sc.nextInt();
        sc.nextLine();

        usuarios.add(new Usuario(nome, sexo, telefone, idade));
        System.out.println("Usuário cadastrado com sucesso!");
    }

    static void realizarEmprestimo() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Título do livro para empréstimo: ");
        String titulo = sc.nextLine();
        System.out.print("Nome do usuário: ");
        String nomeUsuario = sc.nextLine();

        boolean usuarioCadastrado = false;
        for (Usuario usuario : usuarios) {
            if (usuario.getNome().equals(nomeUsuario)) {
                usuarioCadastrado = true;
                break;
            }
        }

        if (usuarioCadastrado) {
            String registro = "Livro: " + titulo + ", Usuário: " + nomeUsuario;
            emprestimos.add(registro);
            System.out.println("Empréstimo registrado: " + registro);
        } else {
            System.out.println("Usuário não cadastrado. Empréstimo não realizado.");
        }
    }


    static void realizarDevolucao() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Título do livro para devolução: ");
        String titulo = sc.nextLine();
        boolean encontrado = false;
        for (String emprestimo : emprestimos) {
            if (emprestimo.contains("Livro: " + titulo)) {
                emprestimos.remove(emprestimo);
                System.out.println("Devolução registrada: " + titulo);
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("Empréstimo não encontrado para o título: " + titulo);
        }
    }

    static void listarEmprestimos() {
        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum empréstimo registrado.");
        } else {
            System.out.println("Lista de empréstimos:");
            for (String emprestimo : emprestimos) {
                System.out.println(emprestimo);
            }
        }
    }
}
