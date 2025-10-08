class Fisica extends Pessoa {
    public Fisica(String nome, String cpf) {
        super(nome, cpf);
    }

    public boolean validarCPF() {
        return getCpf().length() == 11;
    }

    @Override
    public void imprimirDados() {
        System.out.println("Pessoa Física");
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("CPF Válido: " + (validarCPF() ? "Sim" : "Não"));
    }
}
