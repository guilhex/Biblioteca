import java.io.*;
import java.util.Scanner;

public class Livro implements DAO, Serializable {
    public transient Scanner sc = new Scanner(System.in);
    private static final long serialVersionUID = 1L;
    private String titulo, autor, area, editora, edicao;
    private int ano, numeroFolhas;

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
                System.out.println("\nDiretório 'livros' criado com sucesso.");
            } else {
                System.err.println("\nFalha ao criar o diretório 'livros'.");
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
        sc.nextLine();

        System.out.print("Editora: ");
        this.editora = sc.nextLine();

        System.out.print("Edição: ");
        this.edicao = sc.nextLine();

        System.out.print("Área: ");
        this.area = sc.nextLine();

        System.out.print("Número de Folhas: ");
        this.numeroFolhas = sc.nextInt();
        sc.nextLine();
    }

    @Override
    public void gravar() {
        String file = "C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\livros/" + titulo + ".ser";
        try (ObjectOutputStream stream = new ObjectOutputStream(new FileOutputStream(file))) {
            stream.writeObject(this);
            System.out.println("\nLivro cadastrado com sucesso.");
        } catch (IOException e) {
            System.err.println("\nErro ao cadastrar o livro.");
            e.printStackTrace();
        }
    }

    @Override
    public void excluir() {
        File file = new File("C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\livros/" + titulo + ".ser");
        if (file.delete()) {
            System.out.println("\nLivro excluído com sucesso.");
        } else {
            System.out.println("\nNão foi possível excluir o livro.");
        }
    }

    @Override
    public void ler() {
        String file = "C:\\Users\\guilh\\IdeaProjects\\Biblioteca_Parte2\\src\\livros/" + titulo + ".ser";
        try (ObjectInputStream stream = new ObjectInputStream(new FileInputStream(file))) {
            Livro livro = (Livro) stream.readObject();
            System.out.println(livro);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("\nErro ao ler o livro.");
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
