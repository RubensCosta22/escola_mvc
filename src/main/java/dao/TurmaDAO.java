package dao;

import model.Turma;
import dao.FirebaseConexao;
import com.google.cloud.firestore.Firestore;
import java.sql.*;
import java.util.*;
import model.Conexao;

public class TurmaDAO {

    public void inserir(Turma t) {
        String sql = "INSERT INTO turma (idTurma, nmTurma, nmCurso, dsPeriodo, nrSemestre, idProfessor) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, t.getIdTurma());
            stmt.setString(2, t.getNmTurma());
            stmt.setString(3, t.getNmCurso());
            stmt.setString(4, t.getDsPeriodo());
            stmt.setInt(5, t.getNrSemestre());
            stmt.setInt(6, t.getIdProfessor());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao inserir turma: " + e.getMessage());
        }
    }

    public void atualizar(Turma t) {
        String sql = "UPDATE turma SET nmTurma=?, nmCurso=?, dsPeriodo=?, nrSemestre=?, idProfessor=? WHERE idTurma=?";
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, t.getNmTurma());
            stmt.setString(2, t.getNmCurso());
            stmt.setString(3, t.getDsPeriodo());
            stmt.setInt(4, t.getNrSemestre());
            stmt.setInt(5, t.getIdProfessor());
            stmt.setInt(6, t.getIdTurma());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar turma: " + e.getMessage());
        }
    }

    public void deletar(int idTurma) {
        String sql = "DELETE FROM turma WHERE idTurma=?";
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idTurma);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao deletar turma: " + e.getMessage());
        }
    }

    public Turma buscarPorId(int idTurma) {
        String sql = "SELECT * FROM turma WHERE idTurma=?";
        Turma t = null;
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idTurma);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                t = new Turma();
                t.setIdTurma(rs.getInt("idTurma"));
                t.setNmTurma(rs.getString("nmTurma"));
                t.setNmCurso(rs.getString("nmCurso"));
                t.setDsPeriodo(rs.getString("dsPeriodo"));
                t.setNrSemestre(rs.getInt("nrSemestre"));
                t.setIdProfessor(rs.getInt("idProfessor"));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar turma: " + e.getMessage());
        }
        return t;
    }

    public List<Turma> listar() {
        List<Turma> turmas = new ArrayList<>();
        String sql = "SELECT * FROM turma";
        try (Connection conn = Conexao.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Turma t = new Turma();
                t.setIdTurma(rs.getInt("idTurma"));
                t.setNmTurma(rs.getString("nmTurma"));
                t.setNmCurso(rs.getString("nmCurso"));
                t.setDsPeriodo(rs.getString("dsPeriodo"));
                t.setNrSemestre(rs.getInt("nrSemestre"));
                t.setIdProfessor(rs.getInt("idProfessor"));
                turmas.add(t);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar turmas: " + e.getMessage());
        }
        return turmas;
    }
}
