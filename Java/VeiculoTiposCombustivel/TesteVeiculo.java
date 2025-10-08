public class TesteVeiculo {
    public static void main(String[] args) {
        Veiculo carro = new Carro("Fiat", "Uno");
        Veiculo moto = new Moto("Honda", "CG 160");

        carro.abastecer();
        moto.abastecer();
    }
}
