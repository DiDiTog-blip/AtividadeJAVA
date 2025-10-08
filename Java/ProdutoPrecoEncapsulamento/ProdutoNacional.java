public class ProdutoNacional extends Produto {

    public ProdutoNacional(String nome, double preco) {
        super(nome, preco);
    }

    @Override
    public double calcularPrecoFinal() {
        double imposto = getPreco() * 0.15;
        return getPreco() + imposto;
    }
}
