package CadastroAlunosNotas;

public class AlunoEnsinoMedio extends Aluno {
    public AlunoEnsinoMedio(int numNotas) {
        super(numNotas);
    }

    @Override
    public double calcularMedia() {
        double soma = 0;
        for (int i = 0; i < 4; i++) {
            soma += getNota(i);
        }
        return soma / 4;
    }
}
