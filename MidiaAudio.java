package Biblioteca;

public class MidiaAudio extends Obra {
    private String idAudio;
    private String dono;
    public MidiaAudio(String idAudio, String dono) {
        this.idAudio = idAudio;
        this.dono = dono;
    }

    public MidiaAudio(String titulo, String autor, String idAudio, String dono) {
        super(titulo, autor);
        this.idAudio = idAudio;
        this.dono = dono;
    }
    public String getIdAudio() {
        return idAudio;
    }

    public void setIdAudio(String idAudio) {
        this.idAudio = idAudio;
    }

    public String getDono() {
        return dono;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }
}
