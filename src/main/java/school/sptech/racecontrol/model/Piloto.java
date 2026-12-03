package school.sptech.racecontrol.model;

public abstract class Piloto {
    private final int numero;
    private String nome;
    private int pontos;

    public Piloto(int numero, String nome) {
        if (numero <= 0) {
            throw new IllegalArgumentException("Numero deve ser positivo.");
        }
        this.numero = numero;
        setNome(nome);
        this.pontos = 0;
    }

    public abstract int calcularPontos(int posicao);

    public void registrarResultado(int posicao) {
        setPontos(Math.addExact(pontos, calcularPontos(posicao)));
    }

    public int getNumero() { return numero; }
    public String getNome() { return nome; }
    public int getPontos() { return pontos; }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank() || nome.length() > 100) {
            throw new IllegalArgumentException("Nome invalido (1 a 100 caracteres).");
        }
        this.nome = nome;
    }

    public void setPontos(int pontos) {
        if (pontos < 0) {
            throw new IllegalArgumentException("Pontos nao podem ser negativos.");
        }
        this.pontos = pontos;
    }
}
