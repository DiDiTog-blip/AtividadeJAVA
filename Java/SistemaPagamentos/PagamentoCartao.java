package SistemaPagamentos;

public class PagamentoCartao extends Pagamento {
    private String numeroCartao;
    private String nomeTitular;

    public PagamentoCartao(double valor, String numeroCartao, String nomeTitular) {
        super(valor);
        this.numeroCartao = numeroCartao;
        this.nomeTitular = nomeTitular;
    }

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento de R$" + getValor() + " realizado com sucesso através do Cartão de Crédito. Titular: " + nomeTitular);
    }
}
