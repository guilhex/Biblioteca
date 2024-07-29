package Biblioteca;

public class Fotografia extends Obra {
    private String foto;
    private String idF;

    public Fotografia(){

    }

    public Fotografia(String foto, String idF) {
        this.foto = foto;
        this.idF = idF;
    }
    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public String getIdF() {
        return idF;
    }

    public void setIdF(String idF) {
        this.idF = idF;
    }
}
