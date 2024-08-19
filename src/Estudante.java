import java.io.Serializable;

public class Estudante extends Usuario implements Serializable {
    private static final long serialVersionUID = 1L;
    private String serie;

    public Estudante() {
        super();
    }

    public Estudante(String nome, String sexo, String telefone, int idade, String curso) {
        super(nome, sexo, telefone, idade);
        this.serie = curso;
    }

    @Override
    public String toString() {
        return super.toString() + ", Curso: " + serie;
    }

    public void acessarObraDigital(String titulo) {
        System.out.println("Acessando obra digital: " + titulo);
    }

    public void consultarEmprestimos(String nome) {
        // Exemplo de consulta
        System.out.println("Consultando empréstimos para: " + nome);
    }

    public void consultarReservas(String nome) {
        // Exemplo de consulta
        System.out.println("Consultando reservas para: " + nome);
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }
}
