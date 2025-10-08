package SistemaTransportePublico;

public class Metro extends Transporte {
    private int passageirosAtuais;

    public Metro(int capacidade, String linha) {
        super(capacidade, linha);
        this.passageirosAtuais = 0;
    }

    @Override
    public void embarcar(int passageiros) {
        if (passageirosAtuais + passageiros <= capacidade) {
            passageirosAtuais += passageiros;
            System.out.println(passageiros + " passageiros embarcaram no metrô.");
        } else {
            System.out.println("Capacidade excedida. Não é possível embarcar " + passageiros + " passageiros.");
        }
    }

    @Override
    public void desembarcar(int passageiros) {
        if (passageirosAtuais >= passageiros) {
            passageirosAtuais -= passageiros;
            System.out.println(passageiros + " passageiros desembarcaram do metrô.");
        } else {
            System.out.println("Não há passageiros suficientes para desembarcar.");
        }
    }
}
