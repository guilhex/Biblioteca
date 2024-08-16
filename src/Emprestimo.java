import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Emprestimo implements DAO, Serializable {
    private static final long serialVersionUID = 1L;
    private String idUsuario;
    private String tituloLivro;
    private transient Scanner sc = new Scanner(System.in);

    public Emprestimo() {
        criarDiretorio();
    }

    public Emprestimo(String idUsuario, String tituloLivro) {
        this.idUsuario = idUsuario;
        this.tituloLivro = tituloLivro;
    }

    private void criarDiretorio() {
        File dir = new File("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimos/");
        if (!dir.exists()) {
            if (dir.mkdirs()) {
                System.out.println("Diretório 'emprestimos' criado com sucesso.");
            } else {
                System.err.println("Falha ao criar o diretório 'emprestimos'.");
            }
        }
    }

    public void dados() {
        System.out.print("Digite o nome do usuário: ");
        String nomeUsuario = sc.nextLine();
        this.idUsuario = buscarUsuario(nomeUsuario);

        if (this.idUsuario == null) {
            System.out.println("Usuário não encontrado.");
            return;
        }

        System.out.print("Digite o título do livro: ");
        this.tituloLivro = sc.nextLine();
    }

    private String buscarUsuario(String nomeUsuario) {
        Path caminhoPasta = Paths.get("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\usuarios/");
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(caminhoPasta)) {
            for (Path arquivo : stream) {
                if (Files.isRegularFile(arquivo) && arquivo.toString().endsWith(".ser")) {
                    Usuario usuario = lerUsuario(arquivo);
                    if (usuario != null && usuario.getNome().equalsIgnoreCase(nomeUsuario)) {
                        return usuario.getIdUsuario();
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao listar arquivos de usuários: " + e.getMessage());
        }
        return null;
    }

    private Usuario lerUsuario(Path arquivo) {
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(arquivo))) {
            return (Usuario) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao ler o arquivo " + arquivo.getFileName() + ": " + e.getMessage());
            return null;
        }
    }

    private boolean livroCadastrado() {
        Path caminhoArquivo = Paths.get("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\livros", tituloLivro + ".ser");
        return Files.exists(caminhoArquivo);
    }

    private boolean livroEmprestado() {
        Path caminhoDiretorio = Paths.get("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimos");
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(caminhoDiretorio)) {
            for (Path arquivo : stream) {
                if (Files.isRegularFile(arquivo)) {
                    try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(arquivo))) {
                        Emprestimo emprestimo = (Emprestimo) ois.readObject();
                        if (emprestimo.getTituloLivro().equalsIgnoreCase(this.tituloLivro)) {
                            return true;
                        }
                    } catch (IOException | ClassNotFoundException e) {
                        System.err.println("Erro ao ler o arquivo " + arquivo.getFileName() + ": " + e.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao listar arquivos de empréstimos: " + e.getMessage());
        }
        return false;
    }

    @Override
    public void gravar() {
        if (!livroCadastrado()) {
            System.out.println("Livro não cadastrado. Não é possível realizar o empréstimo.");
            return;
        }
        if (livroEmprestado()) {
            System.out.println("O livro já está emprestado.");
            return;
        }

        String filename = "C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimos/" + idUsuario + "_" + tituloLivro + ".ser";
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this);
            System.out.println("Empréstimo gravado com sucesso.");
        } catch (IOException e) {
            System.err.println("Erro ao gravar o empréstimo.");
            e.printStackTrace();
        }
    }

    public void listarEmprestimos() {
        String caminhoDiretorio = "C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimos/";
        File dir = new File(caminhoDiretorio);
        File[] arquivos = dir.listFiles();
        if (arquivos != null) {
            for (File arquivo : arquivos) {
                if (arquivo.isFile()) {
                    System.out.println("Conteúdo do arquivo " + arquivo.getName() + ":");
                    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
                        Emprestimo emprestimo = (Emprestimo) ois.readObject();
                        System.out.println(emprestimo);
                    } catch (IOException | ClassNotFoundException e) {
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

        Path caminhoDiretorio = Paths.get("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimos/");
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(caminhoDiretorio)) {
            boolean devolucaoRealizada = false;

            for (Path arquivo : stream) {
                if (Files.isRegularFile(arquivo)) {
                    try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(arquivo))) {
                        Emprestimo emprestimo = (Emprestimo) ois.readObject();
                        if (emprestimo.getIdUsuario().equalsIgnoreCase(buscarUsuario(nomeUsuario)) && emprestimo.getTituloLivro().equalsIgnoreCase(tituloLivro)) {
                            if (Files.deleteIfExists(arquivo)) {
                                System.out.println("Devolução realizada com sucesso para o arquivo: " + arquivo.getFileName());
                                devolucaoRealizada = true;
                            } else {
                                System.out.println("Não foi possível excluir o arquivo: " + arquivo.getFileName());
                            }
                            break;
                        }
                    } catch (IOException | ClassNotFoundException e) {
                        System.err.println("Erro ao ler o arquivo " + arquivo.getFileName() + ": " + e.getMessage());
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

    @Override
    public void excluir() {
        Path caminhoArquivo = Paths.get("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimos/", idUsuario + "_" + tituloLivro + ".ser");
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
        Path caminhoArquivo = Paths.get("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimos/", idUsuario + "_" + tituloLivro + ".ser");
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(caminhoArquivo))) {
            Emprestimo emprestimo = (Emprestimo) ois.readObject();
            System.out.println(emprestimo);
        } catch (IOException | ClassNotFoundException e) {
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

    // Getters e Setters

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getTituloLivro() {
        return tituloLivro;
    }

    public void setTituloLivro(String tituloLivro) {
        this.tituloLivro = tituloLivro;
    }
}
