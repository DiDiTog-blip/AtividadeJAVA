import java.util.Scanner;

public class TesteFormas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o raio do círculo: ");
        double raio = scanner.nextDouble();
        Circulo circulo = new Circulo(raio);
        circulo.calcularArea();
        System.out.println("A área do círculo é: " + circulo.getArea());

        System.out.print("Digite a largura do retângulo: ");
        double largura = scanner.nextDouble();
        System.out.print("Digite a altura do retângulo: ");
        double altura = scanner.nextDouble();
        Retangulo retangulo = new Retangulo(largura, altura);
        retangulo.calcularArea();
        System.out.println("A área do retângulo é: " + retangulo.getArea());

        scanner.close();
    }
}
