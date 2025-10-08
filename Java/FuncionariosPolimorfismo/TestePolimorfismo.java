public class TestePolimorfismo {
    public static void main(String[] args) {
        Funcionario gerente = new Gerente("Carlos", 45, 5000.00);
        Funcionario vendedor = new Vendedor("Maria", 30, 2000.00, 1500.00);

        System.out.println("Salário do Gerente: R$ " + gerente.calcularSalario());
        System.out.println("Salário do Vendedor: R$ " + vendedor.calcularSalario());
    }
}
