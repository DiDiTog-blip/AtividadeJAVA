public class TesteProduto {
    public static void main(String[] args) {
        Produto produtoNacional = new ProdutoNacional("Produto Nacional", 100.00);
        Produto produtoImportado = new ProdutoImportado("Produto Importado", 100.00);

        System.out.println("Preço final do " + produtoNacional.getNome() + ": R$ " + produtoNacional.calcularPrecoFinal());
        System.out.println("Preço final do " + produtoImportado.getNome() + ": R$ " + produtoImportado.calcularPrecoFinal());
    }
}
