package SistemaTransportePublico;

public class Onibus extends Transporte {
    private int passageirosAtuais;

    public Onibus(int capacidade, String linha) {
        super(capacidade, linha);
        this.passageirosAtuais = 0;
    }

    @Override
    public void embarcar(int passageiros) {
        if (passageirosAtuais + passageiros <= capacidade) {
            passageirosAtuais += passageiros;
            System.out.println(passageiros + " passageiros embarcaram no ônibus.");
        } else {
            System.out.println("Capacidade excedida. Não é possível embarcar " + passageiros + " passageiros.");
        }
    }

    @Override
    public void desembarcar(int passageiros) {
        if (passageirosAtuais >= passageiros) {
            passageirosAtuais -= passageiros;
            System.out.println(passageiros + " passageiros desembarcaram do ônibus.");
        } else {
            System.out.println("Não há passageiros suficientes para desembarcar.");
        }
    }
}
