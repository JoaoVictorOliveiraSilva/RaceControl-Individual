package school.sptech.racecontrol.model;

public class PilotoIniciante extends Piloto {
    private int mesesExperiencia;

    public PilotoIniciante(int numero, String nome, int mesesExperiencia) {
        super(numero, nome);
        setMesesExperiencia(mesesExperiencia);
    }

    @Override
    public int calcularPontos(int posicao) {
        if (posicao == 1) return 8;
        if (posicao == 2) return 5;
        if (posicao == 3) return 3;
        return 0;
    }

    public int getMesesExperiencia() { return mesesExperiencia; }

    public void setMesesExperiencia(int mesesExperiencia) {
        if (mesesExperiencia < 0) {
            throw new IllegalArgumentException("Experiencia nao pode ser negativa.");
        }
        this.mesesExperiencia = mesesExperiencia;
    }
}
