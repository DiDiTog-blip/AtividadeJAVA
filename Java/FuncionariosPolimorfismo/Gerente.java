public class Gerente extends Funcionario {

    public Gerente(String nome, int idade, double salarioBase) {
        super(nome, idade, salarioBase);
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() * 1.10;
    }
}
