public class TesteConta {
    public static void main(String[] args) {
        ContaBancaria contaCorrente = new ContaCorrente("12345", 1000.00);
        ContaBancaria contaPoupanca = new ContaPoupanca("67890", 5000.00);

        contaCorrente.depositar(500.00);
        contaCorrente.sacar(300.00);
        contaPoupanca.depositar(200.00);
        contaPoupanca.sacar(100.00);


        System.out.println("Saldo final da Conta Corrente: R$ " + contaCorrente.getSaldo());
        System.out.println("Saldo final da Conta Poupança: R$ " + contaPoupanca.getSaldo());
    }
}
