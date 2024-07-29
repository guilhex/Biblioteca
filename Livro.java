package Biblioteca;

public class Livro extends Obra{
    private String titulo, autor, area, editora, edicao;
    private int ano, numeroFolhas;
    private boolean emprestimo;

    public Livro(String titulo, String autor, String area, String editora, String edicao, int ano, int numeroFolhas) {
        this.titulo = titulo;
        this.autor = autor;
        this.area = area;
        this.editora = editora;
        this.edicao = edicao;
        this.ano = ano;
        this.numeroFolhas = numeroFolhas;
        this.emprestimo = emprestimo;
    }

    public Livro(String titulo, String autor, int ano, String editora, String edicao, String area, int numeroFolhas){
        emprestimo = true;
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

    public boolean isEmprestimo() {
        return emprestimo = false;
    }

    public void setEmprestimo(boolean emprestimo) {
        this.emprestimo = false;
    }
    public void abrirLivro(){
        System.out.println("Livro aberto");
    }
    public void fecharLivro(){
        System.out.println("Livro fechado");
    }


}
