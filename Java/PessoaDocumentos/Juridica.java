class Juridica extends Pessoa {
    private String cnpj;

    public Juridica(String nome, String cpf, String cnpj) {
        super(nome, cpf);
        this.cnpj = cnpj;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public boolean validarCNPJ() {
        return getCnpj().length() == 14;
    }

    @Override
    public void imprimirDados() {
        System.out.println("Pessoa Jurídica");
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("CNPJ: " + getCnpj());
        System.out.println("CNPJ Válido: " + (validarCNPJ() ? "Sim" : "Não"));
    }
}
