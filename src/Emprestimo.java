public class Emprestimo {
    private String dataEmprest;
    private String horaEmprest;
    private Livro livro;
    private Usuario usuario;

    // Construtor que inicializa todos os atributos
    public Emprestimo(String dataEmprest, String horaEmprest, Livro livro, Usuario usuario) {
        this.dataEmprest = dataEmprest;
        this.horaEmprest = horaEmprest;
        this.livro = livro;
        this.usuario = usuario;
    }

    public String getDataEmprest() {
        return dataEmprest;
    }

    public void setDataEmprest(String dataEmprest) {
        this.dataEmprest = dataEmprest;
    }

    public String getHoraEmprest() {
        return horaEmprest;
    }

    public void setHoraEmprest(String horaEmprest) {
        this.horaEmprest = horaEmprest;
    }

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    // Representação textual do objeto Emprestimo
    @Override
    public String toString() {
        return "Empréstimo [Data: " + dataEmprest + ", Hora: " + horaEmprest +
                ", Livro: " + livro + ", Usuário: " + usuario + "]";
    }
}
