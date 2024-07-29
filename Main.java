//package Bliblioteca;
//
//import java.util.Scanner;
//
//public class Main {
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        Livro livro = new Livro("Amor", "vitor", "Gui", "win", "rui", 2024, 10 );
//        Usuario usuario = new Usuario("Guilherme", "masc", "213", 19);
//        Emprestimos emprestimos = new Emprestimos("23/12/2004", "12:00hrs", livro, usuario);
//
//
//        emprestimos.setLivro(livro);
//       emprestimos.setUsuarios(usuario);
//        emprestimos.setLivro(livro);
//        System.out.println("----Emprestimo----\n");
//        System.out.println("Livro: "+ emprestimos.getLivro().getTitulo());
//        System.out.println("Usuario: "+emprestimos.getUsuarios().getNome());
//        System.out.println("Data: "+emprestimos.getDataEmprest());
//        emprestimos.getLivro().abrirLivro();
//        emprestimos.getLivro().fecharLivro();
//        emprestimos.getUsuarios().lerLivro();
//        emprestimos.devolverLivro();
//
//        Scanner menu = new Scanner(System.in);
//
//        System.out.println("1 - Cadastar Livro");
//        System.out.println("2 - Cadastrar Usuarios");
//        System.out.println("3 - Realizar Emprestimos");
//        System.out.println("4 - Realizar Devolução");
//        System.out.println("4 - Listar todos Emprestimos");
//        System.out.println("5 - Sair");
//
//        int op = menu.nextInt();
//        switch (op) {
//            case 1:
//                System.out.println("---Cadastrando Livro---\n");
//                Livro livro1 = new Livro();
//                System.out.println("Digite o Titulo do Liveo: ");
//                livro1.setTitulo(sc.nextLine());
//                System.out.println("Digite o Nome do Autor: ");
//                livro1.setAutor(sc.nextLine());
//                System.out.println("Digite o Ano do Livro: ");
//                livro1.setAno(sc.nextInt());
//                System.out.println("Digite a Editora do Livro: ");
//                livro1.setEditora(sc.nextLine());
//                System.out.println("Digite a Edição: ");
//                livro1.setEdicao(sc.nextLine());
//                System.out.println("Digite a Area: ");
//                livro1.setArea(sc.nextLine());
//                System.out.println("Digite o Numero de Folhas: ");
//                livro1.setNumeroFolhas(sc.nextInt());
//                break;
//            case 2:
//                System.out.println("---Cadastrando Usuario---");
//                Usuario novo = new Usuario();
//                System.out.println("Digite o Nome: ");
//                novo.setNome(sc.nextLine());
//                System.out.println("Digite a Idade: ");
//                novo.setIdade(sc.nextInt());
//                System.out.println("Digite o Sexo: ");
//                novo.setSexo(sc.nextLine());
//                System.out.println("Digite o Telefone: ");
//                novo.setTelefone(sc.nextLine());
//                break;
//            case 3:
//                System.out.println("---Realizando Emprestimo---");
//
//                break;
//            case 4:
//                System.out.println("---Realizando Devolução---");
//                break;
//            case 5:
//                System.out.println("---Saindo---");
//                break;
//        }
//    }
//}
