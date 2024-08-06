import java.io.*;
import java.nio.file.*;
import java.util.Scanner;

public class Emprestimo implements DAO {
    Scanner sc = new Scanner(System.in);
    private String idUsuario;
    private String tituloLivro;
    private String usuario;


    public Emprestimo() {
        criarDiretorio();
    }

    public Emprestimo(String idUsuario, String tituloLivro) {
        this.idUsuario = idUsuario;
        this.tituloLivro = tituloLivro;
    }

    public void dados() {

        System.out.print("Digite o nome do usuário: ");
        this.usuario = sc.nextLine();
        if (buscaUsuario(this.usuario) != null)
            this.idUsuario = buscaUsuario(this.usuario);
        System.out.print("Digite o título do livro: ");
        this.tituloLivro = sc.nextLine();
    }

    private void criarDiretorio() {
        File dir = new File("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimos/");
        if (!dir.exists()) {
            if (dir.mkdirs()) {
                System.out.println("Diretório 'emprestimos' criado com sucesso.");
            } else {
                System.err.println("Falha ao criar o diretório 'emprestimo'.");
            }
        }
    }

    private boolean usuarioCadastrado() {
        Path caminhoArquivo = Paths.get("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\usuarios/", idUsuario + ".txt");
        if (!Files.exists(caminhoArquivo)) {
            System.err.println("Arquivo de usuários não encontrado: " + caminhoArquivo);
            return false;
        }
        try (BufferedReader br = new BufferedReader(Files.newBufferedReader(caminhoArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.contains("Nome: " + idUsuario)) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo de usuários: " + e.getMessage());
        }
        return false;
    }

    public String buscaUsuario(String nomeUsuario) {
        Path caminhoPasta = Paths.get("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\usuarios/");
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(caminhoPasta)) {
            for (Path arquivo : stream) {
                if (Files.isRegularFile(arquivo)) {
                    String nomeArquivo = arquivo.getFileName().toString();
                    String usuarioId = lerConteudoArquivo(arquivo, nomeUsuario);
                    if (usuarioId != null) {
                        return usuarioId;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao listar arquivos de usuários: " + e.getMessage());
        }
        return null;
    }


    private String lerConteudoArquivo(Path arquivo, String nomeUsuario) {
        try (BufferedReader br = Files.newBufferedReader(arquivo)) {
            String linha;
            while ((linha = br.readLine()) != null) {
                // Verifique a linha para o nome do usuário, ajuste conforme necessário
                if (linha.contains("Nome: " + nomeUsuario)) {
                    // Retorna o nome do arquivo sem a extensão
                    return arquivo.getFileName().toString().replace(".txt", "");
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo " + arquivo.getFileName() + ": " + e.getMessage());
        }
        return null;
    }

    private boolean livroCadastrado() {
        Path caminhoArquivo = Paths.get("src/livros", tituloLivro + ".txt");
        return Files.exists(caminhoArquivo);
    }

    @Override
    public void gravar() {

        if (!livroCadastrado()) {
            System.out.println("Livro não cadastrado. Não é possível realizar o empréstimo.");
            return;
        }

        String filename = "C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimos/" + buscaUsuario(this.usuario) + ".txt";
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            pw.println("Nome do Usuário: " + this.usuario);
            pw.println("Titulo do Livro: " + this.tituloLivro);
            System.out.println("Empreste gravado com sucesso!.");
        } catch (IOException e) {
            System.err.println("Erro ao gravar emprestimo.");
            e.printStackTrace();
        }
    }

    @Override
    public void excluir() {
        Path caminhoArquivo = Paths.get("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimos/", idUsuario + "_" + tituloLivro + ".txt");
        try {
            if (Files.deleteIfExists(caminhoArquivo)) {
                System.out.println("Empréstimo excluído com sucesso!");
            } else {
                System.out.println("Empréstimo não encontrado.");
            }
        } catch (IOException e) {
            System.err.println("Erro ao excluir o arquivo: " + e.getMessage());
        }
    }

    @Override
    public void ler() {

        Path caminhoArquivo = Paths.get("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimos/", idUsuario + ".txt");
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
        excluir();
        gravar();
    }

    @Override
    public String toString() {
        return "Usuário: " + idUsuario + ", Livro: " + tituloLivro;
    }

    public String getNomeUsuario() {
        return idUsuario;
    }

    public void setNomeUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getTituloLivro() {
        return tituloLivro;
    }

    public void setTituloLivro(String tituloLivro) {
        this.tituloLivro = tituloLivro;
    }
}
