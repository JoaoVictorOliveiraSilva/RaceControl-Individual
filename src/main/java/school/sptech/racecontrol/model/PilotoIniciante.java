package school.sptech.racecontrol.model;

public class PilotoIniciante extends Piloto {
    public PilotoIniciante(int numero, String nome) {
        super(numero, nome);
    }

    @Override
    public int calcularPontos(int posicao) {
        if (posicao == 1) return 8;
        if (posicao == 2) return 5;
        if (posicao == 3) return 3;
        return 0;
    }
}
