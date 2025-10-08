package CadastroAlunosNotas;

public class TesteAluno {
    public static void main(String[] args) {
        AlunoEnsinoMedio aluno1 = new AlunoEnsinoMedio(4);
        aluno1.setNota(0, 8);
        aluno1.setNota(1, 7);
        aluno1.setNota(2, 9);
        aluno1.setNota(3, 6);
        System.out.println("Média Aluno Ensino Médio: " + aluno1.calcularMedia());

        AlunoGraduacao aluno2 = new AlunoGraduacao(6);
        aluno2.setNota(0, 7);
        aluno2.setNota(1, 8);
        aluno2.setNota(2, 6);
        aluno2.setNota(3, 9);
        aluno2.setNota(4, 8);
        aluno2.setNota(5, 7);
        System.out.println("Média Aluno Graduação: " + aluno2.calcularMedia());
    }
}
