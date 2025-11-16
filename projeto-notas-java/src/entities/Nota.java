package entities;

public class Nota {
    private double valor;
    private String descricao;

    public Nota() {
    }

    public Nota(double valor, String descricao) {
        this.valor = valor;
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public String getDescricao() {
        return descricao;
    }
}
