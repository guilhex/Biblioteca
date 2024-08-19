import java.io.Serializable;
import java.util.Scanner;

public class Funcionario extends Usuario implements Serializable {
    private static final long serialVersionUID = 1L;
    private String cargo;

    public Funcionario() {
        cadastarUsuario();
    }

    public Funcionario(String nome, String sexo, String telefone, int idade, String cargo) {
        super(nome, sexo, telefone, idade);
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return super.toString() + ", Cargo: " + cargo;
    }
    public void cadastarUsuario(){
        Usuario usuario = new Usuario();
        usuario.dados();
        usuario.gravar();
    }

    public void cadastrarLivro() {
        Livro livro = new Livro();
        livro.dados();
        livro.gravar();
    }
    public void cadastrarUsuario(){
        Usuario usuario = new Usuario();
        usuario.dados();
        usuario.gravar();
    }

    public void excluirLivro() {
        Livro livro = new Livro();
        livro.excluir();
    }

    public void realizarEmprestimoDigital() {
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.dados();
        emprestimo.gravar();
    }

    public void realizarReserva() {
        Reserva reserva = new Reserva();
        reserva.dados();
        reserva.gravar();
    }

    public void realizarDevolucaoDigital() {
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.realizarDevolucao();
    }

    public void consultarEmprestimos() {
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.listarEmprestimos();
    }

    public void consultarReservas() {
        // Lógica para consultar reservas
        System.out.println("Consultando reservas para: ");
        // Pode ser implementado para listar as reservas em um diretório
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
}
