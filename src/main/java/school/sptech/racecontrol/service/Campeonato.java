package school.sptech.racecontrol.service;

import java.sql.SQLException;
import java.util.List;
import school.sptech.racecontrol.dao.PilotoDAO;
import school.sptech.racecontrol.model.Piloto;
import school.sptech.racecontrol.exceptions.CorridaInvalidaException;

public class Campeonato {
    private final String nome;
    private final PilotoDAO pilotoDAO;

    public Campeonato(String nome) {
        this.nome = nome;
        this.pilotoDAO = new PilotoDAO();
    }

    public void cadastrarPiloto(Piloto piloto) throws CorridaInvalidaException, SQLException {
        if (piloto == null) throw new CorridaInvalidaException("Piloto invalido.");
        if (pilotoDAO.buscar(piloto.getNumero()) != null) {
            throw new CorridaInvalidaException("Numero de piloto ja cadastrado.");
        }
        pilotoDAO.cadastrar(piloto);
    }

    public List<Piloto> listarPilotos() throws SQLException {
        return pilotoDAO.listar();
    }

    public Piloto buscarPiloto(int numero) throws CorridaInvalidaException, SQLException {
        Piloto piloto = pilotoDAO.buscar(numero);
        if (piloto == null) {
            throw new CorridaInvalidaException("Piloto nao encontrado: " + numero);
        }
        return piloto;
    }

    public void registrarCorrida(int primeiro, int segundo, int terceiro)
            throws CorridaInvalidaException, SQLException {
        if (primeiro == segundo || primeiro == terceiro || segundo == terceiro) {
            throw new CorridaInvalidaException("Um piloto nao pode ocupar duas posicoes.");
        }
        Piloto p1 = buscarPiloto(primeiro);
        Piloto p2 = buscarPiloto(segundo);
        Piloto p3 = buscarPiloto(terceiro);
        pilotoDAO.salvarPodio(p1, p2, p3);
    }

    public List<Piloto> getClassificacao() throws SQLException {
        List<Piloto> classificacao = listarPilotos();
        // Ordenacao simples por pontos. Empates mantem o menor numero primeiro.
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
