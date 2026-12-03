package school.sptech.racecontrol.model;

public abstract class Piloto {
    private final int numero;
    private String nome;
    private int pontos;

    public Piloto(int numero, String nome) {
        if (numero <= 0 || nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Numero ou nome invalido.");
        }
        this.numero = numero;
        this.nome = nome;
        this.pontos = 0;
    }

    public abstract int calcularPontos(int posicao);

    public void registrarResultado(int posicao) {
        pontos += calcularPontos(posicao);
    }

    public int getNumero() { return numero; }
    public String getNome() { return nome; }
    public int getPontos() { return pontos; }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome invalido.");
        }
        this.nome = nome;
    }
}
