package school.sptech.racecontrol;

import school.sptech.racecontrol.database.Conexao;
import school.sptech.racecontrol.exceptions.CorridaInvalidaException;
import school.sptech.racecontrol.model.Piloto;
import school.sptech.racecontrol.model.PilotoIniciante;
import school.sptech.racecontrol.model.PilotoProfissional;
import school.sptech.racecontrol.service.Campeonato;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Connection conexao = Conexao.conectar()) {
            System.out.println("Conexao com MySQL realizada!");
        } catch (SQLException e) {
            System.out.println("Erro de conexao: " + e.getMessage());
            return;
        }
        Campeonato campeonato = new Campeonato("RaceControl Cup");
        try (Scanner scanner = new Scanner(System.in)) {
            int opcao = -1;
            while (opcao != 0) {
                mostrarMenu(campeonato.getNome());
                try {
                    opcao = lerInteiro(scanner, "Escolha: ");
                    switch (opcao) {
                        case 1 -> cadastrar(scanner, campeonato);
                        case 2 -> mostrarPilotos(campeonato.listarPilotos());
                        case 3 -> mostrarPiloto(campeonato.buscarPiloto(lerInteiro(scanner, "Numero: ")));
                        case 4 -> registrarCorrida(scanner, campeonato);
                        case 5 -> mostrarClassificacao(campeonato.getClassificacao());
                        case 0 -> System.out.println("Sistema encerrado.");
                        default -> System.out.println("Opcao invalida.");
                    }
                } catch (CorridaInvalidaException | IllegalArgumentException e) {
                    System.out.println("Operacao rejeitada: " + e.getMessage());
                } catch (SQLException e) {
                    System.out.println("Erro no banco: " + e.getMessage());
                }
            }
        }
    }

    private static void mostrarMenu(String nome) {
        System.out.println("\n========== " + nome + " ==========");
        System.out.println("1 - Cadastrar piloto");
        System.out.println("2 - Listar pilotos");
        System.out.println("3 - Buscar piloto pelo numero");
        System.out.println("4 - Registrar corrida");
        System.out.println("5 - Exibir classificacao");
        System.out.println("0 - Sair");
    }

    private static int lerInteiro(Scanner scanner, String mensagem) {
        System.out.print(mensagem);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Digite um numero inteiro.");
        }
    }

    private static void cadastrar(Scanner scanner, Campeonato campeonato)
            throws CorridaInvalidaException, SQLException {
        int numero = lerInteiro(scanner, "Numero do piloto: ");
        System.out.print("Nome: ");
        String nome = scanner.nextLine().trim();
        int categoria = lerInteiro(scanner, "1 - Profissional | 2 - Iniciante: ");
        Piloto piloto;
        if (categoria == 1) {
            System.out.print("Equipe: ");
            piloto = new PilotoProfissional(numero, nome, scanner.nextLine().trim());
        } else if (categoria == 2) {
            int meses = lerInteiro(scanner, "Meses de experiencia: ");
            piloto = new PilotoIniciante(numero, nome, meses);
        } else {
            throw new IllegalArgumentException("Categoria invalida.");
        }
        campeonato.cadastrarPiloto(piloto);
        System.out.println("Piloto cadastrado com sucesso!");
    }

    private static void mostrarPiloto(Piloto piloto) {
        String dados = piloto.getNumero() + " - " + piloto.getNome()
                + " | " + piloto.getPontos() + " pontos";
        if (piloto instanceof PilotoProfissional) {
            PilotoProfissional profissional = (PilotoProfissional) piloto;
            dados += " | Profissional | Equipe: " + profissional.getEquipe();
        } else if (piloto instanceof PilotoIniciante) {
            PilotoIniciante iniciante = (PilotoIniciante) piloto;
            dados += " | Iniciante | Experiencia: " + iniciante.getMesesExperiencia() + " meses";
        }
        System.out.println(dados);
    }

    private static void mostrarPilotos(List<Piloto> pilotos) {
        if (pilotos.isEmpty()) System.out.println("Nenhum piloto cadastrado.");
        for (Piloto piloto : pilotos) mostrarPiloto(piloto);
    }

    private static void registrarCorrida(Scanner scanner, Campeonato campeonato)
            throws CorridaInvalidaException, SQLException {
        int primeiro = lerInteiro(scanner, "Numero do 1o colocado: ");
        int segundo = lerInteiro(scanner, "Numero do 2o colocado: ");
        int terceiro = lerInteiro(scanner, "Numero do 3o colocado: ");
        campeonato.registrarCorrida(primeiro, segundo, terceiro);
        System.out.println("Corrida registrada com sucesso!");
    }

    private static void mostrarClassificacao(List<Piloto> pilotos) {
        if (pilotos.isEmpty()) System.out.println("Nenhum piloto cadastrado.");
        int posicao = 1;
        for (Piloto piloto : pilotos) {
            System.out.println(posicao + " - " + piloto.getNome() + " | " + piloto.getPontos() + " pontos");
            posicao++;
        }
    }
}
