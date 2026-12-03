package school.sptech.racecontrol.model;

public class PilotoProfissional extends Piloto {
    public PilotoProfissional(int numero, String nome) {
        super(numero, nome);
    }

    @Override
    public int calcularPontos(int posicao) {
        if (posicao == 1) return 10;
        if (posicao == 2) return 6;
        if (posicao == 3) return 4;
        return 0;
    }
}
