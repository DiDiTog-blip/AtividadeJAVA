public class TesteAnimal {
    public static void main(String[] args) {
        Animal cachorro = new Cachorro("Rex", 5);
        Animal gato = new Gato("Mimi", 3);

        cachorro.emitirSom();
        gato.emitirSom();
    }
}
