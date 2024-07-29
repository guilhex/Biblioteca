package Biblioteca;

public class Obra {
    private String titulo;
    private String autor;
    public String getTitulo() {
        return titulo;
    }

    public Obra(){

    }
    public Obra(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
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
}
