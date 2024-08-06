import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Usuario implements DAO {
    Scanner sc = new Scanner(System.in);
    private String nome, sexo, telefone;
    private int idade;

    private int id;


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


        System.out.print("Digite o nome: ");
        this.nome = sc.nextLine();

        System.out.print("Digite o sexo: ");
        this.sexo = sc.nextLine();

        System.out.print("Digite o telefone: ");
        this.telefone = sc.nextLine();

        System.out.print("Digite a idade: ");
        this.idade = Integer.parseInt(sc.nextLine());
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

        public int contid() {
            int cont = 0;
            String caminhoPasta = "C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\usuarios/";
            File pasta = new File(caminhoPasta);

            if (pasta.isDirectory()) {
                File[] arquivos = pasta.listFiles();
                if (arquivos != null) {
                    cont = arquivos.length;
                    for (File arquivo : arquivos) {
                        if (arquivo.isFile()) {
                           // lerConteudoArquivo(arquivo);
                        }
                    }
                }
            } else {
                System.out.println("O caminho especificado não é uma pasta.");
            }
            return cont;
        }
    @Override
    public void gravar() {
        this.id = contid();
        this.id++;
        String filename = "C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\usuarios/" +id+ ".txt";
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {;
            pw.println("Nome: " +nome);
            pw.println("Sexo: " +sexo);
            pw.println("Telefone: " + telefone);
            pw.println("Idade: " + idade);
            pw.flush();
            System.out.println("Usuario cadastrado com sucesso.");
        } catch (IOException e) {
            System.err.println("Erro ao cadastrar o Usuario.");
            e.printStackTrace();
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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
