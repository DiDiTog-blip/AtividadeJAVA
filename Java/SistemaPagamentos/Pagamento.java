package SistemaPagamentos;

public abstract class Pagamento {
    private double valor;

    public Pagamento(double valor) {
        if (valor > 0) {
            this.valor = valor;
        } else {
            System.out.println("Valor do pagamento deve ser positivo.");
        }
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        if (valor > 0) {
            this.valor = valor;
        } else {
            System.out.println("Valor do pagamento deve ser positivo.");
        }
    }

    public abstract void processarPagamento();
}
