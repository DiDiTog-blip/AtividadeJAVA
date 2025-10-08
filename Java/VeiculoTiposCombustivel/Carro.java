public class Carro extends Veiculo {

    public Carro(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void abastecer() {
        System.out.println("Abastecendo o carro com gasolina.");
    }
}
