import java.util.Scanner;

public class Main1 {

    private static final Scanner sc = new Scanner(System.in);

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
            sc.nextLine(); // Consumir a quebra de linha

            switch (opcao) {
                case 1:
                    Livro livro = new Livro();
                    livro.dados();
                    livro.gravar();
                    break;

                case 2:
                    Usuario usuario = new Estudante();
                    usuario.dados();
                    usuario.gravar();
                    break;

                case 3:
                    Emprestimo emprestimo = new Emprestimo();
                    emprestimo.dados();
                    emprestimo.gravar();
                    break;

                case 4:
                    Emprestimo emprestimoDevolucao = new Emprestimo();
                    emprestimoDevolucao.realizarDevolucao();
                    break;

                case 5:
                    Emprestimo emprestimoListar = new Emprestimo();
                    emprestimoListar.listarEmprestimos();
                    break;

                case 6:
                    System.out.println("Saindo...");
                    sc.close();
                    return;

                default:
                    System.out.println("Opção inválida! Por favor, escolha uma opção válida.");
            }
        }
    }
}
