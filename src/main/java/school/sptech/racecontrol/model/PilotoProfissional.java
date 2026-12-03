package school.sptech.racecontrol.model;

public class PilotoProfissional extends Piloto {
    private String equipe;

    public PilotoProfissional(int numero, String nome, String equipe) {
        super(numero, nome);
        setEquipe(equipe);
    }

    @Override
    public int calcularPontos(int posicao) {
        if (posicao == 1) return 10;
        if (posicao == 2) return 6;
        if (posicao == 3) return 4;
        return 0;
    }

    public String getEquipe() { return equipe; }

    public void setEquipe(String equipe) {
        if (equipe == null || equipe.isBlank() || equipe.length() > 100) {
            throw new IllegalArgumentException("Equipe invalida (1 a 100 caracteres).");
        }
        this.equipe = equipe;
    }
}
