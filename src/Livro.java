import java.io.*;
import java.util.*;

public class Livro implements DAO {
    private String titulo, autor, area, editora, edicao;
    private int ano, numeroFolhas;
    private String statusMensagem;

    // Construtor
    public Livro(String titulo, String autor, int ano, String editora, String edicao, String area, int numeroFolhas) {
        this.titulo = titulo;
        this.autor = autor;
        this.area = area;
        this.editora = editora;
        this.edicao = edicao;
        this.ano = ano;
        this.numeroFolhas = numeroFolhas;
        criarDiretorio(); // Garante que o diretório existe
    }

    private void criarDiretorio() {
        File dir = new File("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\livros");
        if (!dir.exists()) {
            if (dir.mkdirs()) {
                System.out.println("Diretório 'livros' criado com sucesso.");
            } else {
                System.err.println("Falha ao criar o diretório 'livros'.");
            }
        }
    }

    public static Livro dados() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Título: ");
        String titulo = sc.nextLine();

        System.out.print("Autor: ");
        String autor = sc.nextLine();

        System.out.print("Ano: ");
        int ano = sc.nextInt();
        sc.nextLine();

        System.out.print("Editora: ");
        String editora = sc.nextLine();

        System.out.print("Edição: ");
        String edicao = sc.nextLine();

        System.out.print("Área: ");
        String area = sc.nextLine();

        System.out.print("Número de Folhas: ");
        int numeroFolhas = sc.nextInt();
        sc.nextLine();

        return new Livro(titulo, autor, ano, editora, edicao, area, numeroFolhas);
    }

    @Override
    public void gravar() {
        String filename = "C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\livros/" + titulo + ".txt";
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            pw.println("Título: " + titulo);
            pw.println("Autor: " + autor);
            pw.println("Ano: " + ano);
            pw.println("Editora: " + editora);
            pw.println("Edição: " + edicao);
            pw.println("Área: " + area);
            pw.println("Número de Folhas: " + numeroFolhas);
            System.out.println("Livro cadastrado com sucesso.");
        } catch (IOException e) {
            System.err.println("Erro ao cadastrar o livro.");
            e.printStackTrace();
        }
    }

    @Override
    public void excluir() {
        String filename = "livros/" + titulo + ".txt";
        File file = new File(filename);
        if (file.delete()) {
            statusMensagem = "Livro excluído com sucesso.";
            System.out.println(statusMensagem);
        } else {
            statusMensagem = "Não foi possível excluir o livro.";
            System.out.println(statusMensagem);
        }
    }

    @Override
    public void ler() {
        String filename = "livros/" + titulo + ".txt";
        File file = new File(filename);
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o livro.");
            e.printStackTrace();
        }
    }

    @Override
    public void atualizar() {
        excluir();
        gravar();
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public String getEdicao() {
        return edicao;
    }

    public void setEdicao(String edicao) {
        this.edicao = edicao;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public int getNumeroFolhas() {
        return numeroFolhas;
    }

    public void setNumeroFolhas(int numeroFolhas) {
        this.numeroFolhas = numeroFolhas;
    }

    @Override
    public String toString() {
        return titulo + " (" + ano + ")";
    }
}
