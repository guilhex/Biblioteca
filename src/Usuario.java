import java.io.*;
import java.util.Scanner;

public class Usuario implements DAO, Serializable {
    private static final long serialVersionUID = 1L;
    private String idUsuario;
    private String nome;
    private String sexo;
    private String telefone;
    private int idade;

    private transient Scanner sc = new Scanner(System.in);

    public Usuario() {
        criarDiretorio();
    }

    public Usuario(String idUsuario, String nome, String sexo, String telefone, int idade) {
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.sexo = sexo;
        this.telefone = telefone;
        this.idade = idade;
    }

    private void criarDiretorio() {
        File dir = new File("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\usuarios/");
        if (!dir.exists()) {
            if (dir.mkdirs()) {
                System.out.println("Diretório 'usuarios' criado com sucesso.");
            } else {
                System.err.println("Falha ao criar o diretório 'usuarios'.");
            }
        }
    }

    public void dados() {
        System.out.print("Nome: ");
        this.nome = sc.nextLine();

        System.out.print("Sexo: ");
        this.sexo = sc.nextLine();

        System.out.print("Telefone: ");
        this.telefone = sc.nextLine();

        System.out.print("Idade: ");
        this.idade = sc.nextInt();
        sc.nextLine(); // Consumir a quebra de linha

        // Gerar ID automaticamente baseado no nome do usuário
        this.idUsuario = gerarIdUsuario(nome);
    }

    private String gerarIdUsuario(String nome) {
        return nome.replaceAll("\\s+", "_").toLowerCase(); // Substitui espaços por "_" e transforma em minúsculas
    }

    @Override
    public void gravar() {
        String filename = "C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\usuarios/" + idUsuario + ".ser";
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this);
            System.out.println("Usuário cadastrado com sucesso.");
        } catch (IOException e) {
            System.err.println("Erro ao cadastrar o usuário.");
            e.printStackTrace();
        }
    }

    @Override
    public void excluir() {
        File file = new File("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\usuarios/" + idUsuario + ".ser");
        if (file.delete()) {
            System.out.println("Usuário excluído com sucesso.");
        } else {
            System.out.println("Não foi possível excluir o usuário.");
        }
    }

    @Override
    public void ler() {
        String filename = "C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\usuarios/" + idUsuario + ".ser";
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Usuario usuario = (Usuario) ois.readObject();
            System.out.println(usuario);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao ler o usuário.");
            e.printStackTrace();
        }
    }

    @Override
    public void atualizar() {
        excluir();
        gravar();
    }

    @Override
    public String toString() {
        return "ID: " + idUsuario + ", Nome: " + nome + ", Sexo: " + sexo +
                ", Telefone: " + telefone + ", Idade: " + idade;
    }

    // Getters e Setters

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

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
