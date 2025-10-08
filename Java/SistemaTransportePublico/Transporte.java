package SistemaTransportePublico;

public abstract class Transporte {
    protected int capacidade;
    protected String linha;

    public Transporte(int capacidade, String linha) {
        this.capacidade = capacidade;
        this.linha = linha;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public String getLinha() {
        return linha;
    }

    public abstract void embarcar(int passageiros);
    public abstract void desembarcar(int passageiros);
}
