package entities;

public class Curso {
    private int id;
    private String titulo;

    public Curso() {
    }

    public Curso(int id, String titulo) {
        this.id = id;
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }
}
