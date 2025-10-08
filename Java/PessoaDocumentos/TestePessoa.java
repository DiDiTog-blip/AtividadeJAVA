public class TestePessoa {
    public static void main(String[] args) {
        Fisica pessoaFisica = new Fisica("João Silva", "12345678901");
        System.out.println("Testando Pessoa Física:");
        pessoaFisica.imprimirDados();

        System.out.println();

        Juridica pessoaJuridica = new Juridica("Empresa XYZ", "12345678901", "12345678000195");
        System.out.println("Testando Pessoa Jurídica:");
        pessoaJuridica.imprimirDados();
    }
}
