import java.io.*;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Emprestimo implements DAO, Serializable {
    private static final long serialVersionUID = 1L;
    private String livroTitulo;
    private String usuarioNome;
    private String dataEmprestimo;

    public Emprestimo() {
        criarDiretorio();
    }

    public Emprestimo(String livroTitulo, String usuarioNome, String dataEmprestimo) {
        this.livroTitulo = livroTitulo;
        this.usuarioNome = usuarioNome;
        this.dataEmprestimo = dataEmprestimo;
    }

    public void dados() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Título do livro: ");
        this.livroTitulo = sc.nextLine();

        System.out.print("Nome do usuário: ");
        this.usuarioNome = sc.nextLine();

        System.out.print("Data de empréstimo: ");
        this.dataEmprestimo = sc.nextLine();
    }

    private void criarDiretorio() {
        File dir = new File("C:\\Users\\2023101202010002\\Downloads\\Biblioteca_Parte3\\Biblioteca_Parte3\\src\\emprestimos/");
        if (!dir.exists()) {
            if (dir.mkdirs()) {
                System.out.println("\nDiretório 'livros' criado com sucesso.");
            } else {
                System.err.println("\nFalha ao criar o diretório 'livros'.");
            }
        }
    }
    @Override
    public void gravar() {
        String file = "C:\\Users\\2023101202010002\\Downloads\\Biblioteca_Parte3\\Biblioteca_Parte3\\src\\emprestimos/" + livroTitulo + "_" + usuarioNome + ".ser";
        try (ObjectOutputStream stream = new ObjectOutputStream(new FileOutputStream(file))) {
            stream.writeObject(this);
            System.out.println("\nEmpréstimo cadastrado com sucesso.");
        } catch (IOException e) {
            System.err.println("\nErro ao cadastrar o empréstimo.");
            e.printStackTrace();
        }
    }

    @Override
    public void excluir() {
        File file = new File("C:\\Users\\2023101202010002\\Downloads\\Biblioteca_Parte3\\Biblioteca_Parte3\\src\\emprestimos/" + livroTitulo + "_" + usuarioNome + ".ser");
        if (file.delete()) {
            System.out.println("\nEmpréstimo excluído com sucesso.");
        } else {
            System.out.println("\nNão foi possível excluir o empréstimo.");
        }
    }

    @Override
    public void ler() {
        String file = "C:\\Users\\2023101202010002\\Downloads\\Biblioteca_Parte3\\Biblioteca_Parte3\\src\\emprestimos/" + livroTitulo + "_" + usuarioNome + ".ser";
        try (ObjectInputStream stream = new ObjectInputStream(new FileInputStream(file))) {
            Emprestimo emprestimo = (Emprestimo) stream.readObject();
            System.out.println(emprestimo);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("\nErro ao ler o empréstimo.");
            e.printStackTrace();
        }
    }

    @Override
    public void atualizar() {
        excluir();
        gravar();
    }

    public void realizarDevolucao() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o nome do usuário: ");
        String nomeUsuario = sc.nextLine();
        System.out.print("Digite o título do livro: ");
        String tituloLivro = sc.nextLine();

        Path caminhoDiretorio = Paths.get("C:\\Users\\2023101202010002\\Downloads\\Biblioteca_Parte3\\Biblioteca_Parte3\\src\\emprestimos/");
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(caminhoDiretorio)) {
            boolean devolucaoRealizada = false;

            for (Path arquivo : stream) {
                if (Files.isRegularFile(arquivo)) {
                    try (ObjectInputStream stream1 = new ObjectInputStream(Files.newInputStream(arquivo))) {
                        Emprestimo emprestimo = (Emprestimo) stream1.readObject();
                        if (emprestimo.getUsuarioNome().equalsIgnoreCase(nomeUsuario) && emprestimo.getLivroTitulo().equalsIgnoreCase(tituloLivro)) {
                            if (Files.deleteIfExists(arquivo)) {
                                System.out.println("\nDevolução realizada com sucesso para o arquivo: " + arquivo.getFileName());
                                devolucaoRealizada = true;
                            } else {
                                System.out.println("\nNão foi possível excluir o arquivo: " + arquivo.getFileName());
                            }
                            break;
                        }
                    } catch (IOException | ClassNotFoundException e) {
                        System.err.println("\nErro ao ler o arquivo " + arquivo.getFileName() + ": " + e.getMessage());
                    }
                }
            }

            if (!devolucaoRealizada) {
                System.out.println("\nNenhum empréstimo encontrado para devolução com o nome e título fornecidos.");
            }
        } catch (IOException e) {
            System.err.println("\nErro ao listar arquivos de empréstimos: " + e.getMessage());
        }
    }
    public void listarEmprestimos() {
        String caminhoDiretorio = "C:\\Users\\2023101202010002\\Downloads\\Biblioteca_Parte3\\Biblioteca_Parte3\\src\\emprestimos/";
        File dir = new File(caminhoDiretorio);
        File[] arquivos = dir.listFiles();
        if (arquivos != null) {
            for (File arquivo : arquivos) {
                if (arquivo.isFile()) {
                    System.out.println("\nConteúdo do arquivo " + arquivo.getName());
                    try (ObjectInputStream stream = new ObjectInputStream(new FileInputStream(arquivo))) {
                        Emprestimo emprestimo = (Emprestimo) stream.readObject();
                        System.out.println(emprestimo);
                    } catch (IOException | ClassNotFoundException e) {
                        System.err.println("\nErro ao ler o arquivo " + arquivo.getName() + ": " + e.getMessage());
                    }
                }
            }
        } else {
            System.out.println("\nDiretório de empréstimos não encontrado");
        }
    }

    @Override
    public String toString() {
        return "Título do Livro: " + livroTitulo + ", Nome do Usuário: " + usuarioNome + ", Data do Empréstimo: " + dataEmprestimo;
    }

    // Getters e Setters

    public String getLivroTitulo() {
        return livroTitulo;
    }

    public void setLivroTitulo(String livroTitulo) {
        this.livroTitulo = livroTitulo;
    }

    public String getUsuarioNome() {
        return usuarioNome;
    }

    public void setUsuarioNome(String usuarioNome) {
        this.usuarioNome = usuarioNome;
    }

    public String getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(String dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }
}
