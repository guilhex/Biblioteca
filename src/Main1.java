import java.util.Scanner;

public class Main1 {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("Menu Principal");
            System.out.println("1. Login Funcionário");
            System.out.println("2. Login Usuário");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            int escolha = sc.nextInt();
            sc.nextLine();

            switch (escolha) {
                case 1:
                    loginFuncionario();
                    break;
                case 2:
                    loginUsuario();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private static void loginFuncionario() {
        Funcionario funcionario = new Funcionario();

        while (true) {
            System.out.println("\nMenu Funcionário");
            System.out.println("1. Cadastrar Livro");
            System.out.println("2. Cadastrar Usuário");
            System.out.println("3. Excluir Livro");
            System.out.println("4. Realizar Empréstimo Digital");
            System.out.println("5. Realizar Reserva");
            System.out.println("6. Realizar Devolução Digital");
            System.out.println("7. Consultar Empréstimos");
            System.out.println("8. Consultar Reservas");
            System.out.println("9. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            int escolha = sc.nextInt();
            sc.nextLine();

            switch (escolha) {
                case 1:
                    System.out.println("\n----Cadastrando Livro----");
                    funcionario.cadastrarLivro();
                    break;
                case 2:
                    System.out.println("\n----Cadastrando Usuário----");
                    funcionario.cadastrarUsuario();
                    break;
                case 3:
                    System.out.println("\n----Excluindo Livro----");
                    funcionario.excluirLivro();
                    break;
                case 4:
                    System.out.println("\n----Realizando Empréstimo Digital----");
                    funcionario.realizarEmprestimoDigital();
                    break;
                case 5:
                    System.out.println("\n----Realizando Reserva----");
                    funcionario.realizarReserva();
                    break;
                case 6:
                    System.out.println("\n----Realizando Devolução Digital----");
                    funcionario.realizarDevolucaoDigital();
                    break;
                case 7:
                    System.out.println("\n----Consultando Empréstimos----");
                    funcionario.consultarEmprestimos();
                    break;
                case 8:
                    System.out.println("\n----Consultando Reservas----");
                    funcionario.consultarReservas();
                    break;
                case 9:
                    return;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private static void loginUsuario() {
        Usuario usuario = new Usuario();

        while (true) {
            System.out.println("\nMenu Usuário");
            System.out.println("1. Realizar Empréstimo Digital");
            System.out.println("2. Realizar Reserva");
            System.out.println("3. Realizar Devolução Digital");
            System.out.println("4. Consultar Empréstimos");
            System.out.println("5. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            int escolha = sc.nextInt();
            sc.nextLine();

            switch (escolha) {
                case 1:
                    System.out.println("\n----Realizando Empréstimo Digital----");
                    usuario.realizarEmprestimoDigital();
                    break;
                case 2:
                    System.out.println("\n----Realizando Reserva----");
                    usuario.realizarReserva();
                    break;
                case 3:
                    usuario.realizarDevolucaoDigital();
                    break;
                case 4:
                    System.out.println("\n----Consultando Empréstimos----");
                    usuario.consultarEmprestimos();
                    break;
                case 5:
                    return; // Voltar ao Menu Principal
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }
}
