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
        File dir = new File("C:\\Users\\2023101202010002\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimos/");
        if (!dir.exists()) {
            if (dir.mkdirs()) {
                System.out.println("Diretório 'emprestimos' criado com sucesso.");
            } else {
                System.err.println("Falha ao criar o diretório 'emprestimo'.");
            }
        }
    }

    public String buscaUsuario(String nomeUsuario) {
        Path caminhoPasta = Paths.get("C:\\Users\\2023101202010002\\IdeaProjects\\Biblioteca_Parte2\\src\\usuarios/");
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

        String filename = "C:\\Users\\2023101202010002\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimos/" + buscaUsuario(this.usuario) + ".txt";
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            pw.println("Nome do Usuário: " + this.usuario);
            pw.println("Titulo do Livro: " + this.tituloLivro);
            System.out.println("Empreste gravado com sucesso!.");
        } catch (IOException e) {
            System.err.println("Erro ao gravar emprestimo.");
            e.printStackTrace();
        }
    }

    public void listarEmprestimos() {
        String caminhoDiretorio = "C:\\Users\\2023101202010002\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimos\\";
        File dir = new File(caminhoDiretorio);
        File[] arquivos = dir.listFiles();
        if (arquivos != null) {
            for (File arquivo : arquivos) {
                if (arquivo.isFile()) {
                    System.out.println("Conteúdo do arquivo " + arquivo.getName() + ":");
                    try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
                        String linha;
                        while ((linha = br.readLine()) != null) {
                            System.out.println(linha);
                        }
                    } catch (IOException e) {
                        System.err.println("Erro ao ler o arquivo " + arquivo.getName() + ": " + e.getMessage());
                    }
                }
            }
        } else {
            System.out.println("Diretório de empréstimos não encontrado ou vazio.");
        }
    }

    public void realizarDevolucao() {
        System.out.print("Digite o nome do usuário: ");
        String nomeUsuario = sc.nextLine();
        System.out.print("Digite o título do livro: ");
        String tituloLivro = sc.nextLine();

        Path caminhoDiretorio = Paths.get("C:\\Users\\2023101202010002\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimos\\");

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(caminhoDiretorio)) {
            boolean devolucaoRealizada = false;

            for (Path arquivo : stream) {
                if (Files.isRegularFile(arquivo)) {
                    // Verificar se o arquivo contém as informações necessárias
                    if (verificarConteudoArquivo(arquivo, nomeUsuario, tituloLivro)) {
                        // Excluir o arquivo se o conteúdo corresponder
                        if (Files.deleteIfExists(arquivo)) {
                            System.out.println("Devolução realizada com sucesso para o arquivo: " + arquivo.getFileName());
                            devolucaoRealizada = true;
                        } else {
                            System.out.println("Não foi possível excluir o arquivo: " + arquivo.getFileName());
                        }
                       break;
                    }
                }
            }

            if (!devolucaoRealizada) {
                System.out.println("Nenhum empréstimo encontrado para devolução com o nome e título fornecidos.");
            }
        } catch (IOException e) {
            System.err.println("Erro ao listar arquivos de empréstimos: " + e.getMessage());
        }
    }

    private boolean verificarConteudoArquivo(Path arquivo, String nomeUsuario, String tituloLivro) {
        try (BufferedReader br = Files.newBufferedReader(arquivo)) {
            String linha;
            boolean nomeCorreto = false;
            boolean tituloCorreto = false;

            while ((linha = br.readLine()) != null) {
                if (linha.contains("Nome do Usuário: " + nomeUsuario)) {
                    nomeCorreto = true;
                }
                if (linha.contains("Titulo do Livro: " + tituloLivro)) {
                    tituloCorreto = true;
                }
            }

            return nomeCorreto && tituloCorreto;
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo " + arquivo.getFileName() + ": " + e.getMessage());
            return false;
        }
    }

    @Override
    public void excluir() {
        Path caminhoArquivo = Paths.get("C:\\Users\\2023101202010002\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimos/", idUsuario + "_" + tituloLivro + ".txt");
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

        Path caminhoArquivo = Paths.get("C:\\Users\\2023101202010002\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimos/", idUsuario + ".txt");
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
