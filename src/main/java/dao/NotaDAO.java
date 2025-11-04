package dao;

import model.Nota;
import dao.FirebaseConexao;
import com.google.cloud.firestore.Firestore;
import java.sql.*;
import java.util.*;
import model.Conexao;

public class NotaDAO {

    public void inserir(Nota n) {
        String sql = "INSERT INTO notas (idNota, nrNota, nrSemestre, idProfessor) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, n.getIdNota());
            stmt.setDouble(2, n.getNrNota());
            stmt.setInt(3, n.getNrSemestre());
            stmt.setInt(4, n.getIdProfessor());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao inserir nota: " + e.getMessage());
        }
    }

    public void atualizar(Nota n) {
        String sql = "UPDATE notas SET nrNota=?, nrSemestre=?, idProfessor=? WHERE idNota=?";
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, n.getNrNota());
            stmt.setInt(2, n.getNrSemestre());
            stmt.setInt(3, n.getIdProfessor());
            stmt.setInt(4, n.getIdNota());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar nota: " + e.getMessage());
        }
    }

    public void deletar(int idNota) {
        String sql = "DELETE FROM notas WHERE idNota=?";
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idNota);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao deletar nota: " + e.getMessage());
        }
    }

    public Nota buscarPorId(int idNota) {
        String sql = "SELECT * FROM notas WHERE idNota=?";
        Nota n = null;
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idNota);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                n = new Nota();
                n.setIdNota(rs.getInt("idNota"));
                n.setNrNota(rs.getDouble("nrNota"));
                n.setNrSemestre(rs.getInt("nrSemestre"));
                n.setIdProfessor(rs.getInt("idProfessor"));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar nota: " + e.getMessage());
        }
        return n;
    }

    public List<Nota> listar() {
        List<Nota> notas = new ArrayList<>();
        String sql = "SELECT * FROM notas";
        try (Connection conn = Conexao.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Nota n = new Nota();
                n.setIdNota(rs.getInt("idNota"));
                n.setNrNota(rs.getDouble("nrNota"));
                n.setNrSemestre(rs.getInt("nrSemestre"));
                n.setIdProfessor(rs.getInt("idProfessor"));
                notas.add(n);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar notas: " + e.getMessage());
        }
        return notas;
    }
}
