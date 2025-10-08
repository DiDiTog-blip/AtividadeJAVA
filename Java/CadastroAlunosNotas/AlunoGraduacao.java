package CadastroAlunosNotas;

public class AlunoGraduacao extends Aluno {
    public AlunoGraduacao(int numNotas) {
        super(numNotas);
    }

    @Override
    public double calcularMedia() {
        double soma = 0;
        for (int i = 0; i < 6; i++) {
            soma += getNota(i);
        }
        return soma / 6;
    }
}
