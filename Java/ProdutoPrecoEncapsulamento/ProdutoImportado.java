public class ProdutoImportado extends Produto {

    public ProdutoImportado(String nome, double preco) {
        super(nome, preco);
    }

    @Override
    public double calcularPrecoFinal() {
        double imposto = getPreco() * 0.30;
        return getPreco() + imposto;
    }
}
