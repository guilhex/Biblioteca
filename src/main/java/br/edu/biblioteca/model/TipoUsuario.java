package br.edu.biblioteca.model;

public enum TipoUsuario {
    ESTUDANTE("Estudante"), PROFESSOR("Professor"), FUNCIONARIO("Funcionário");

    private final String descricao;
    TipoUsuario(String descricao) { this.descricao = descricao; }
    public String descricao() { return descricao; }

    public static TipoUsuario fromCode(int code) {
        return switch (code) {
            case 1 -> ESTUDANTE;
            case 2 -> PROFESSOR;
            case 3 -> FUNCIONARIO;
            default -> throw new IllegalArgumentException("Tipo de usuário inválido.");
        };
    }
}
