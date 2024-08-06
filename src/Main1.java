import java.io.*;
import java.util.Scanner;

public class Main1 {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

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
            sc.nextLine();
            switch (opcao) {
                case 1:
                    Livro livro = new Livro();
                    livro.dados();
                    livro.gravar();
                    break;
                case 2:

                    Usuario usuario = new Usuario();
                    usuario.dados();
                    usuario.gravar();

                    break;
                case 3:
                    Emprestimo emprestimo = new Emprestimo();
                    emprestimo.dados();
                    emprestimo.gravar();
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

    private static void realizarDevolucao() {
        System.out.print("Título do livro para devolução: ");
        String titulo = sc.nextLine();
        System.out.print("Nome do usuário: ");
        String nomeUsuario = sc.nextLine();

        // Define o caminho do arquivo de empréstimo
        String dirtEmprestimos = "Biblioteca_Parte2\\src\\emprestimos";
        String arqEmprestimo = dirtEmprestimos + "\\" + nomeUsuario + "_" + titulo + ".txt";
        File arq = new File(arqEmprestimo);

        if (arq.exists()) {
            if (arq.delete()) {
                System.out.println("Devolução registrada: Livro - " + titulo + ", Usuário - " + nomeUsuario);
            } else {
                System.out.println("Nao foi possivel deletar o arquivo de devolução.");
            }
        } else {
            System.out.println("Empréstimo não encontrado para o livro - " + titulo + " e usuário - " + nomeUsuario);
        }
    }

    private static void listarEmprestimos() {
        String caminhoArquivo = "C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimos/";

        try (BufferedReader ler = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            while ((linha = ler.readLine()) != null) {
                System.out.println(linha);
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo de empréstimos: " + e.getMessage());
        }
    }
}
