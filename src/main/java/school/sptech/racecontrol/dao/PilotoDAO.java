package school.sptech.racecontrol.dao;

import school.sptech.racecontrol.database.Conexao;
import school.sptech.racecontrol.model.Piloto;
import school.sptech.racecontrol.model.PilotoProfissional;
import school.sptech.racecontrol.model.PilotoIniciante;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PilotoDAO {
    public void cadastrar(Piloto piloto) throws SQLException {
        String sql = "INSERT INTO piloto (numero, nome, pontos, categoria, equipe, meses_experiencia) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, piloto.getNumero());
            stmt.setString(2, piloto.getNome());
            stmt.setInt(3, piloto.getPontos());
            if (piloto instanceof PilotoProfissional) {
                PilotoProfissional profissional = (PilotoProfissional) piloto;
                stmt.setString(4, "PROFISSIONAL");
                stmt.setString(5, profissional.getEquipe());
                stmt.setNull(6, Types.INTEGER);
            } else if (piloto instanceof PilotoIniciante) {
                PilotoIniciante iniciante = (PilotoIniciante) piloto;
                stmt.setString(4, "INICIANTE");
                stmt.setNull(5, Types.VARCHAR);
                stmt.setInt(6, iniciante.getMesesExperiencia());
            } else {
                throw new IllegalArgumentException("Categoria invalida.");
            }
            stmt.executeUpdate();
        }
    }

    public List<Piloto> listar() throws SQLException {
        List<Piloto> pilotos = new ArrayList<>();
        String sql = "SELECT * FROM piloto ORDER BY numero";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {
            while (resultado.next()) {
                pilotos.add(montarPiloto(resultado));
            }
        }
        return pilotos;
    }

    public Piloto buscar(int numero) throws SQLException {
        String sql = "SELECT * FROM piloto WHERE numero = ?";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, numero);
            try (ResultSet resultado = stmt.executeQuery()) {
                if (resultado.next()) return montarPiloto(resultado);
            }
        }
        return null;
    }

    // Transacao: ou os tres resultados sao gravados, ou nenhum e gravado.
    public void salvarPodio(Piloto primeiro, Piloto segundo, Piloto terceiro) throws SQLException {
        try (Connection conexao = Conexao.conectar()) {
            conexao.setAutoCommit(false);
            try {
                somarPontos(conexao, primeiro.getNumero(), primeiro.calcularPontos(1));
                somarPontos(conexao, segundo.getNumero(), segundo.calcularPontos(2));
                somarPontos(conexao, terceiro.getNumero(), terceiro.calcularPontos(3));
                conexao.commit();
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        }
    }

    private void somarPontos(Connection conexao, int numero, int pontos) throws SQLException {
        String sql = "UPDATE piloto SET pontos = pontos + ? WHERE numero = ?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, pontos);
            stmt.setInt(2, numero);
            if (stmt.executeUpdate() != 1) {
                throw new SQLException("Piloto nao encontrado ao atualizar: " + numero);
            }
        }
    }

    // Reconstrucao da subclasse a partir da categoria salva no banco.
    private Piloto montarPiloto(ResultSet resultado) throws SQLException {
        int numero = resultado.getInt("numero");
        String nome = resultado.getString("nome");
        String categoria = resultado.getString("categoria");
        Piloto piloto;
        if ("PROFISSIONAL".equals(categoria)) {
            piloto = new PilotoProfissional(numero, nome, resultado.getString("equipe"));
        } else if ("INICIANTE".equals(categoria)) {
            piloto = new PilotoIniciante(numero, nome, resultado.getInt("meses_experiencia"));
        } else {
            throw new SQLException("Categoria desconhecida: " + categoria);
        }
        piloto.setPontos(resultado.getInt("pontos"));
        return piloto;
    }
}
