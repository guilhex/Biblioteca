import java.io.*;
import java.nio.file.*;
import java.util.Scanner;

public class Emprestimo implements DAO {
    Scanner sc = new Scanner(System.in);
    private String nomeUsuario;
    private String tituloLivro;

    public Emprestimo() {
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

    private void garantirDiretorio() {
        Path diretorio = Paths.get("src/emprestimos");
        if (Files.notExists(diretorio)) {
            try {
                Files.createDirectories(diretorio);
            } catch (IOException e) {
                System.err.println("Erro ao criar o diretório: " + e.getMessage());
            }
        }
    }

    private boolean usuarioCadastrado() {
        Path caminhoArquivo = Paths.get("src/usuarios", "usuario.txt");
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

        garantirDiretorio();
        Path caminhoArquivo = Paths.get("src/emprestimos", nomeUsuario + "_" + tituloLivro + ".txt");
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(caminhoArquivo, StandardOpenOption.CREATE, StandardOpenOption.APPEND))) {
            pw.println("Nome do Usuário: " + nomeUsuario);
            pw.println("Título do Livro: " + tituloLivro);
            pw.println("----------");
            System.out.println("Empréstimo gravado com sucesso!");
        } catch (IOException e) {
            System.err.println("Erro ao gravar o arquivo: " + e.getMessage());
        }
    }

    @Override
    public void excluir() {
        Path caminhoArquivo = Paths.get("C:src/emprestimos", nomeUsuario + "_" + tituloLivro + ".txt");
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
