import java.io.*;
import java.nio.file.*;
import java.util.Scanner;

public class Emprestimo implements DAO {
    Scanner sc = new Scanner(System.in);
    private String nomeUsuario;
    private String tituloLivro;

    public Emprestimo() {
        criarDiretorio();
    }

    public Emprestimo(String nomeUsuario, String tituloLivro) {
        this.nomeUsuario = nomeUsuario;
        this.tituloLivro = tituloLivro;
    }

    public Emprestimo inserirdados() {

        System.out.print("Digite o nome do usuário: ");
        String nomeUsuario = sc.nextLine();

        System.out.print("Digite o título do livro: ");
        String tituloLivro = sc.nextLine();

        return new Emprestimo(nomeUsuario, tituloLivro);
    }

    private void criarDiretorio() {
        File dir = new File("C:\\Users\\2023101202010002\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimo/");
        if (!dir.exists()) {
            if (dir.mkdirs()) {
                System.out.println("Diretório 'emprestimos' criado com sucesso.");
            } else {
                System.err.println("Falha ao criar o diretório 'emprestimo'.");
            }
        }
    }

    private boolean usuarioCadastrado() {
        Path caminhoArquivo = Paths.get("C:\\Users\\2023101202010002\\IdeaProjects\\Biblioteca_Parte2\\src\\usuarios",++".txt");
        if (!Files.exists(caminhoArquivo)) {
            System.err.println("Arquivo de usuários não encontrado: " + caminhoArquivo);
            return false;
        }
        try (BufferedReader br = new BufferedReader(Files.newBufferedReader(caminhoArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.contains("Nome: " + nomeUsuario)) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo de usuários: " + e.getMessage());
        }
        return false;
    }

    private boolean livroCadastrado() {
        Path caminhoArquivo = Paths.get("src/livros", tituloLivro + ".txt");
        return Files.exists(caminhoArquivo);
    }

    @Override
    public void gravar() {

        if (!usuarioCadastrado()) {
            System.out.println("Usuário não cadastrado. Não é possível realizar o empréstimo.");
            return;
        }

        if (!livroCadastrado()) {
            System.out.println("Livro não cadastrado. Não é possível realizar o empréstimo.");
            return;
        }

        String filename = "C:\\Users\\2023101202010002\\IdeaProjects\\Biblioteca_Parte2\\src\\emprestimo/" + nomeUsuario +"_"+ tituloLivro + ".txt";
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            pw.println("Nome dp Usuário: " + nomeUsuario);
            pw.println("Titulo do Livro: " + tituloLivro);
            System.out.println("Empreste gravado com sucesso!.");
        } catch (IOException e) {
            System.err.println("Erro ao gravar emprestimo.");
            e.printStackTrace();
        }
    }

    @Override
    public void excluir() {
        Path caminhoArquivo = Paths.get("C:\\Users\\2023101202010002\\IdeaProjects\\Biblioteca_Parte2", nomeUsuario + "_" + tituloLivro + ".txt");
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

        Path caminhoArquivo = Paths.get("src/emprestimos", nomeUsuario + "_" + tituloLivro + ".txt");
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
        return "Usuário: " + nomeUsuario + ", Livro: " + tituloLivro;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getTituloLivro() {
        return tituloLivro;
    }

    public void setTituloLivro(String tituloLivro) {
        this.tituloLivro = tituloLivro;
    }
}
