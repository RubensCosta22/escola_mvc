package model; // Altere para 'dao' se for o pacote correto

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    // 🛑 ATUALIZE ESTAS CREDENCIAIS
    private static final String URL = "jdbc:jtds:sqlserver://localhost:1433/SEU_DB";
    private static final String USER = "sa";        // seu usuário do SQL Server
    private static final String PASSWORD = "123456"; // sua senha do SQL Server

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Driver jTDS (Resolvido pelo Maven)
            Class.forName("net.sourceforge.jtds.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conexão SQL Server via jTDS estabelecida.");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Erro: Driver jTDS não encontrado. Verifique o pom.xml.");
        } catch (SQLException e) {
            System.err.println("❌ Erro de Conexão SQL: " + e.getMessage());
        }
        return conn; // Retorna null se falhar, o que causa o NullPointerException no ProfessorDAO
    }
}
