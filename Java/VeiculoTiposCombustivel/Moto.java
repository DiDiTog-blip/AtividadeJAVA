public class Moto extends Veiculo {

    public Moto(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void abastecer() {
        System.out.println("Abastecendo a moto com etanol.");
    }
}
