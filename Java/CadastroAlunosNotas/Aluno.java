package CadastroAlunosNotas;

public abstract class Aluno {
    private double[] notas;

    public Aluno(int numNotas) {
        notas = new double[numNotas];
    }

    public double getNota(int indice) {
        return notas[indice];
    }

    public void setNota(int indice, double nota) {
        if (nota >= 0 && nota <= 10) {
            notas[indice] = nota;
        }
    }

    public abstract double calcularMedia();
}
