import java.io.*;
import java.util.Scanner;

public class Usuario implements DAO, Serializable {
    private static final long serialVersionUID = 1L;
    private String nome;
    private String sexo;
    private String telefone;
    private int idade;

    public Usuario() {
        criarDiretorio();
    }

    public Usuario(String nome, String sexo, String telefone, int idade) {
        this.nome = nome;
        this.sexo = sexo;
        this.telefone = telefone;
        this.idade = idade;
    }

    public void dados() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nome: ");
        this.nome = sc.nextLine();

        System.out.print("Sexo: ");
        this.sexo = sc.nextLine();

        System.out.print("Telefone: ");
        this.telefone = sc.nextLine();

        System.out.print("Idade: ");
        this.idade = sc.nextInt();
        sc.nextLine();
    }

    private void criarDiretorio() {
        File dir = new File("C:\\Users\\2023101202010002\\Downloads\\Biblioteca_Parte3\\Biblioteca_Parte3\\src\\Usuarios/");
        if (!dir.exists()) {
            if (dir.mkdirs()) {
                System.out.println("\nDiretório 'usuarios' criado com sucesso.");
            } else {
                System.err.println("\nFalha ao criar o diretório 'usuarios'.");
            }
        }
    }

    @Override
    public void gravar() {
        String file = "C:\\Users\\2023101202010002\\Downloads\\Biblioteca_Parte3\\Biblioteca_Parte3\\src\\Usuarios/" + nome + ".ser";
        try (ObjectOutputStream stream = new ObjectOutputStream(new FileOutputStream(file))) {
            stream.writeObject(this);
            System.out.println("\nUsuario cadastrado com sucesso.");
        } catch (IOException e) {
            System.err.println("\nErro ao cadastrar o livro.");
            e.printStackTrace();
        }
    }

    @Override
    public void excluir() {
        File file = new File("C:\\Users\\2023101202010002\\Downloads\\Biblioteca_Parte3\\Biblioteca_Parte3\\src\\Usuarios/" + nome + ".ser");
        if (file.delete()) {
            System.out.println("\nUsuario excluído com sucesso.");
        } else {
            System.out.println("\nNão foi possível excluir o livro.");
        }
    }

    @Override
    public void ler() {
        String file = "C:\\Users\\2023101202010002\\Downloads\\Biblioteca_Parte3\\Biblioteca_Parte3\\src\\Usuarios/" + nome + ".ser";
        try (ObjectInputStream stream = new ObjectInputStream(new FileInputStream(file))) {
            Livro livro = (Livro) stream.readObject();
            System.out.println(livro);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("\nErro ao ler o Usuario.");
            e.printStackTrace();
        }
    }

    public void realizarEmprestimoDigital() {
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.dados();
        emprestimo.gravar();
    }

    public void realizarReserva() {
        Reserva reserva = new Reserva();
        reserva.dados();
        reserva.gravar();
    }

    public void realizarDevolucaoDigital() {
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.realizarDevolucao();
    }
    public void consultarEmprestimos(){
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.listarEmprestimos();
    }

    @Override
    public void atualizar() {
        excluir();
        gravar();
    }


    @Override
    public String toString() {
        return "Nome: " + nome + ", Sexo: " + sexo + ", Telefone: " + telefone + ", Idade: " + idade;
    }

    // Getters e Setters

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

}
