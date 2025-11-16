package entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Matricula {
    private int id;
    private LocalDate data;
    private Aluno aluno;
    private Curso curso;
    private List<Nota> notas = new ArrayList<>();

    public Matricula() {
    }

    public Matricula(int id, LocalDate data, Aluno aluno, Curso curso) {
        this.id = id;
        this.data = data;
        this.aluno = aluno;
        this.curso = curso;
    }

    public void adicionarNota(Nota nota) {
        notas.add(nota);
    }

    public double calcularMedia() {
        return notas.stream().mapToDouble(Nota::getValor).average().orElse(0);
    }
}


