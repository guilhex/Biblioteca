import java.io.Serializable;
import java.util.Scanner;

public class Estudante extends Usuario implements Serializable {
    private static final long serialVersionUID = 1L;
    private String serie;

    public Estudante() {
        super();
    }

    public Estudante(String idUsuario, String nome, String sexo, String telefone, int idade, String curso) {
        super(idUsuario, nome, sexo, telefone, idade);
        this.serie = curso;
    }

    @Override
    public void dados() {
        Scanner sc = new Scanner(System.in);
        super.dados();
        System.out.print("Curso: ");
        this.serie = sc.nextLine();
    }

    @Override
    public String toString() {
        return super.toString() + ", Curso: " + serie;
    }

    // Getter e Setter para curso
    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }
}
