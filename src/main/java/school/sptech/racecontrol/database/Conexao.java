package school.sptech.racecontrol.database;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Conexao {
    public static Connection conectar() throws SQLException {
        Properties config = new Properties();
        try (FileInputStream arquivo = new FileInputStream("database.properties")) {
            config.load(arquivo);
        } catch (IOException e) {
            throw new SQLException("Crie database.properties na raiz do projeto. Veja o README.", e);
        }
        return DriverManager.getConnection(
                config.getProperty("db.url"),
                config.getProperty("db.user"),
                config.getProperty("db.password", ""));
    }
}
