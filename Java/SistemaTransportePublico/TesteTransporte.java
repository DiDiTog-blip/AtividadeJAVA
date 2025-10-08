package SistemaTransportePublico;

public class TesteTransporte {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus(50, "Linha 1");
        onibus1.embarcar(30);
        onibus1.embarcar(25);
        onibus1.desembarcar(10);
        
        Metro metro1 = new Metro(100, "Linha Verde");
        metro1.embarcar(80);
        metro1.desembarcar(50);
        metro1.embarcar(30);
    }
}
