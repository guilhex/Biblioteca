import java.io.*;
import java.util.Scanner;

public class Reserva implements DAO, Serializable {
    private static final long serialVersionUID = 1L;
    private String livroTitulo;
    private String usuarioNome;
    private String dataReserva;

    public Reserva() {}

    public Reserva(String livroTitulo, String usuarioNome, String dataReserva) {
        this.livroTitulo = livroTitulo;
        this.usuarioNome = usuarioNome;
        this.dataReserva = dataReserva;
    }

    public void dados() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Título do livro: ");
        this.livroTitulo = sc.nextLine();

        System.out.print("Nome do usuário: ");
        this.usuarioNome = sc.nextLine();

        System.out.print("Data da reserva: ");
        this.dataReserva = sc.nextLine();
    }

    @Override
    public void gravar() {
        String file = "C:\\Users\\2023101202010002\\IdeaProjects\\Biblioteca_Parte3\\src\\reservas/" + livroTitulo + "_" + usuarioNome + ".ser";
        try (ObjectOutputStream stream = new ObjectOutputStream(new FileOutputStream(file))) {
            stream.writeObject(this);
            System.out.println("\nReserva cadastrada com sucesso.");
        } catch (IOException e) {
            System.err.println("\nErro ao cadastrar a reserva.");
            e.printStackTrace();
        }
    }

    @Override
    public void excluir() {
        File file = new File("C:\\Users\\2023101202010002\\IdeaProjects\\Biblioteca_Parte3\\src\\reservas/" + livroTitulo + "_" + usuarioNome + ".ser");
        if (file.delete()) {
            System.out.println("\nReserva excluída com sucesso.");
        } else {
            System.out.println("\nNão foi possível excluir a reserva.");
        }
    }

    @Override
    public void ler() {
        String file = "C:\\Users\\2023101202010002\\IdeaProjects\\Biblioteca_Parte3\\src\\reservas/" + livroTitulo + "_" + usuarioNome + ".ser";
        try (ObjectInputStream stream = new ObjectInputStream(new FileInputStream(file))) {
            Reserva reserva = (Reserva) stream.readObject();
            System.out.println(reserva);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("\nErro ao ler a reserva.");
            e.printStackTrace();
        }
    }

    @Override
    public void atualizar() {
        excluir();
        gravar();
    }

    @Override
    public String toString() {
        return "Título do Livro: " + livroTitulo + ", Nome do Usuário: " + usuarioNome + ", Data da Reserva: " + dataReserva;
    }

    // Getters e Setters

    public String getLivroTitulo() {
        return livroTitulo;
    }

    public void setLivroTitulo(String livroTitulo) {
        this.livroTitulo = livroTitulo;
    }

    public String getUsuarioNome() {
        return usuarioNome;
    }

    public void setUsuarioNome(String usuarioNome) {
        this.usuarioNome = usuarioNome;
    }

    public String getDataReserva() {
        return dataReserva;
    }

    public void setDataReserva(String dataReserva) {
        this.dataReserva = dataReserva;
    }
}

