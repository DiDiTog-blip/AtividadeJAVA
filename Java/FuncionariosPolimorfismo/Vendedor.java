public class Vendedor extends Funcionario {

    private double comissao;

    public Vendedor(String nome, int idade, double salarioBase, double comissao) {
        super(nome, idade, salarioBase);
        this.comissao = comissao;
    }

    public double getComissao() {
        return comissao;
    }

    public void setComissao(double comissao) {
        this.comissao = comissao;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + comissao;
    }
}
