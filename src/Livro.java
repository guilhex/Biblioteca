import java.io.*;
import java.util.Scanner;

public class Livro implements DAO, Serializable {
    private static final long serialVersionUID = 1L;
    private String titulo;
    private String autor;
    private String area;
    private String editora;
    private String edicao;
    private int ano;
    private int numeroFolhas;

    private transient Scanner sc = new Scanner(System.in);

    public Livro() {
        criarDiretorio();
    }

    public Livro(String titulo, String autor, String area, String editora, String edicao, int ano, int numeroFolhas) {
        this.titulo = titulo;
        this.autor = autor;
        this.area = area;
        this.editora = editora;
        this.edicao = edicao;
        this.ano = ano;
        this.numeroFolhas = numeroFolhas;
    }

    private void criarDiretorio() {
        File dir = new File("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\livros/");
        if (!dir.exists()) {
            if (dir.mkdirs()) {
                System.out.println("Diretório 'livros' criado com sucesso.");
            } else {
                System.err.println("Falha ao criar o diretório 'livros'.");
            }
        }
    }

    public void dados() {
        System.out.print("Título: ");
        this.titulo = sc.nextLine();

        System.out.print("Autor: ");
        this.autor = sc.nextLine();

        System.out.print("Ano: ");
        this.ano = sc.nextInt();
        sc.nextLine(); // Consumir a quebra de linha

        System.out.print("Editora: ");
        this.editora = sc.nextLine();

        System.out.print("Edição: ");
        this.edicao = sc.nextLine();

        System.out.print("Área: ");
        this.area = sc.nextLine();

        System.out.print("Número de Folhas: ");
        this.numeroFolhas = sc.nextInt();
        sc.nextLine(); // Consumir a quebra de linha
    }

    @Override
    public void gravar() {
        String filename = "C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\livros/" + titulo + ".ser";
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this);
            System.out.println("Livro cadastrado com sucesso.");
        } catch (IOException e) {
            System.err.println("Erro ao cadastrar o livro.");
            e.printStackTrace();
        }
    }

    @Override
    public void excluir() {
        File file = new File("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\livros/" + titulo + ".ser");
        if (file.delete()) {
            System.out.println("Livro excluído com sucesso.");
        } else {
            System.out.println("Não foi possível excluir o livro.");
        }
    }

    @Override
    public void ler() {
        String filename = "C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\livros/" + titulo + ".ser";
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Livro livro = (Livro) ois.readObject();
            System.out.println(livro);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao ler o livro.");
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
        return "Título: " + titulo + ", Autor: " + autor + ", Ano: " + ano +
                ", Editora: " + editora + ", Edição: " + edicao + ", Área: " + area +
                ", Número de Folhas: " + numeroFolhas;
    }

    // Getters e Setters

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
}
