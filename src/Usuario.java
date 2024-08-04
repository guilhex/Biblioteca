import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Usuario implements DAO {
    private String nome, sexo, telefone;
    private int idade;

    public Usuario() {
    }

    public Usuario(String nome, String sexo, String telefone, int idade) {
        this.nome = nome;
        this.sexo = sexo;
        this.telefone = telefone;
        this.idade = idade;
    }

    public static Usuario dados() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite o sexo: ");
        String sexo = scanner.nextLine();

        System.out.print("Digite o telefone: ");
        String telefone = scanner.nextLine();

        System.out.print("Digite a idade: ");
        int idade = Integer.parseInt(scanner.nextLine());

        return new Usuario(nome, sexo, telefone, idade);
    }
    private void garantirDiretorio() {
        Path diretorio = Paths.get("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\usuarios");
        if (Files.notExists(diretorio)) {
            try {
                Files.createDirectories(diretorio);
            } catch (IOException e) {
                System.err.println("Erro ao criar o diretório: " + e.getMessage());
            }
        }
    }

    @Override
    public void gravar() {
        garantirDiretorio();
        Path caminhoArquivo = Paths.get("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\usuarios", "usuario.txt");
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(caminhoArquivo))) {
            pw.println("Nome: " + nome);
            pw.println("Sexo: " + sexo);
            pw.println("Telefone: " + telefone);
            pw.println("Idade: " + idade);
            pw.flush();
            System.out.println("Usuário gravado com sucesso!");
        } catch (IOException e) {
            System.err.println("Erro ao gravar o arquivo: " + e.getMessage());
        }
    }

    @Override
    public void excluir() {
        Path caminhoArquivo = Paths.get("usuarios", "usuario.txt");
        try {
            if (Files.deleteIfExists(caminhoArquivo)) {
                System.out.println("Usuário excluído com sucesso!");
            } else {
                System.out.println("Usuário não encontrado.");
            }
        } catch (IOException e) {
            System.err.println("Erro ao excluir o arquivo: " + e.getMessage());
        }
    }

    @Override
    public void ler() {
        Path caminhoArquivo = Paths.get("usuarios", "usuario.txt");
        try (BufferedReader br = new BufferedReader(Files.newBufferedReader(caminhoArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }

    @Override
    public void atualizar() {
        excluir();  // Primeiro exclui o arquivo existente
        gravar();   // Em seguida grava o arquivo atualizado
    }

    @Override
    public String toString() {
        return nome + " (" + idade + " anos)";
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

    public void lerLivro() {
        System.out.println("Usuário lendo o livro...");
    }


}
