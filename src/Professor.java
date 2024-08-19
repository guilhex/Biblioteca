import java.io.Serializable;
import java.util.Scanner;

public class Professor extends Usuario implements Serializable {
    private static final long serialVersionUID = 1L;
    private String area;

    public Professor() {
        super();
    }

    public Professor(String nome, String sexo, String telefone, int idade, String area) {
        super(nome, sexo, telefone, idade);
        this.area = area;
    }

    @Override
    public String toString() {
        return super.toString() + ", Área: " + area;
    }


    public void acessarObraDigital() {
        System.out.println("Acessando obra digital: ");
    }

    public void consultarEmprestimos() {
        System.out.println("Consultando empréstimos para: ");
    }

    public void consultarReservas() {
        System.out.println("Consultando reservas para: ");
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }
}
