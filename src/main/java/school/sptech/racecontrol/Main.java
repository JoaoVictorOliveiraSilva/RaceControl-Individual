package school.sptech.racecontrol;

import school.sptech.racecontrol.model.Piloto;
import school.sptech.racecontrol.model.PilotoProfissional;
import school.sptech.racecontrol.model.PilotoIniciante;
import school.sptech.racecontrol.service.Campeonato;
import school.sptech.racecontrol.exceptions.CorridaInvalidaException;

public class Main {
    public static void main(String[] args) {
        Campeonato campeonato = new Campeonato("RaceControl Cup");
        try {
            campeonato.cadastrarPiloto(new PilotoProfissional(44, "Lucas"));
            campeonato.cadastrarPiloto(new PilotoProfissional(16, "Rafael"));
            campeonato.cadastrarPiloto(new PilotoIniciante(23, "Marina"));
            campeonato.cadastrarPiloto(new PilotoIniciante(7, "Beatriz"));

            campeonato.registrarCorrida(44, 23, 16);
            campeonato.registrarCorrida(23, 16, 7);

            System.out.println(campeonato.getNome());
            System.out.println("Classificacao geral:");
            int posicao = 1;
            for (Piloto piloto : campeonato.getClassificacao()) {
                System.out.println(posicao + " - " + piloto.getNome()
                        + " | " + piloto.getPontos() + " pontos");
                posicao++;
            }
        } catch (CorridaInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            campeonato.registrarCorrida(44, 44, 23);
        } catch (CorridaInvalidaException e) {
            System.out.println("Corrida rejeitada: " + e.getMessage());
        }
    }
}
