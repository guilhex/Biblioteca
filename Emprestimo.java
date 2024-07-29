package Biblioteca;



public class Emprestimo {
    private String dataEmprest;
    private String horaEmprest;
    private Livro livro;
    private Usuario usuario;

    public Emprestimo(Livro livro, Usuario usuario) {
    }

    public String getDataEmprest() {
        return dataEmprest;
    }

    public Emprestimo(String dataEmprest, String horaEmprest, Livro livro, Usuario usuarios) {
        this.dataEmprest = dataEmprest;
        this.horaEmprest = horaEmprest;
        this.livro = livro;
        this.usuario = usuarios;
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

    public void devolverLivro(){
        System.out.println("Livro devolvido");
        livro.setEmprestimo(false);
    }
}
