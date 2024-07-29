package Biblioteca;

public class Funcionario extends Usuario {
    private String cargo;

    public Funcionario(String nome, String sexo, String telefone, int idade) {
        super(nome, sexo, telefone, idade);
    }
}
