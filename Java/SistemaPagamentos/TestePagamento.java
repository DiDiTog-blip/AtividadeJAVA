package SistemaPagamentos;

public class TestePagamento {
    public static void main(String[] args) {
        PagamentoCartao pagamentoCartao = new PagamentoCartao(150.75, "1234-5678-9012-3456", "João Silva");
        System.out.println("Testando Pagamento com Cartão:");
        pagamentoCartao.processarPagamento(); 
        
        System.out.println();

        PagamentoBoleto pagamentoBoleto = new PagamentoBoleto(100.50, "123456789012345678901234567890");
        System.out.println("Testando Pagamento com Boleto:");
        pagamentoBoleto.processarPagamento(); 
    }
}
