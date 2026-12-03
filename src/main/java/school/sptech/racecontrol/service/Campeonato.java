package school.sptech.racecontrol.service;

import java.util.ArrayList;
import java.util.List;
import school.sptech.racecontrol.model.Piloto;
import school.sptech.racecontrol.exceptions.CorridaInvalidaException;

public class Campeonato {
    private final String nome;
    private final List<Piloto> pilotos;

    public Campeonato(String nome) {
        this.nome = nome;
        this.pilotos = new ArrayList<>();
    }

    public void cadastrarPiloto(Piloto piloto) throws CorridaInvalidaException {
        if (piloto == null) {
            throw new CorridaInvalidaException("Piloto invalido.");
        }
        for (Piloto cadastrado : pilotos) {
            if (cadastrado.getNumero() == piloto.getNumero()) {
                throw new CorridaInvalidaException("Numero de piloto ja cadastrado.");
            }
        }
        pilotos.add(piloto);
    }

    public Piloto buscarPiloto(int numero) throws CorridaInvalidaException {
        for (Piloto piloto : pilotos) {
            if (piloto.getNumero() == numero) {
                return piloto;
            }
        }
        throw new CorridaInvalidaException("Piloto nao encontrado: " + numero);
    }

    // Cada chamada registra uma nova corrida, informando os tres primeiros.
    public void registrarCorrida(int primeiro, int segundo, int terceiro)
            throws CorridaInvalidaException {
        if (primeiro == segundo || primeiro == terceiro || segundo == terceiro) {
            throw new CorridaInvalidaException("Um piloto nao pode ocupar duas posicoes.");
        }
        // Busca todos antes de alterar os pontos, evitando resultados parciais.
        Piloto p1 = buscarPiloto(primeiro);
        Piloto p2 = buscarPiloto(segundo);
        Piloto p3 = buscarPiloto(terceiro);
        p1.registrarResultado(1);
        p2.registrarResultado(2);
        p3.registrarResultado(3);
    }

    public List<Piloto> getClassificacao() {
        List<Piloto> classificacao = new ArrayList<>(pilotos);
        // Ordenacao simples, do maior para o menor numero de pontos.
        for (int i = 0; i < classificacao.size(); i++) {
            for (int j = 0; j < classificacao.size() - 1 - i; j++) {
                if (classificacao.get(j).getPontos() < classificacao.get(j + 1).getPontos()) {
                    Piloto auxiliar = classificacao.get(j);
                    classificacao.set(j, classificacao.get(j + 1));
                    classificacao.set(j + 1, auxiliar);
                }
            }
        }
        return classificacao;
    }

    public String getNome() { return nome; }
}
