package dao;

import model.Funcionario;
import dao.FirebaseConexao;
import com.google.cloud.firestore.Firestore;
import java.sql.*;
import java.util.*;
import model.Conexao;

public class FuncionarioDAO {

    public void inserir(Funcionario f) {
        String sql = "INSERT INTO funcionarios (idCPF, nmFuncionario, dsFuncao, nrSalario, dtEntrada) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, f.getIdCPF());
            stmt.setString(2, f.getNmFuncionario());
            stmt.setString(3, f.getDsFuncao());
            stmt.setDouble(4, f.getNrSalario());
            stmt.setDate(5, new java.sql.Date(f.getDtEntrada().getTime()));
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao inserir funcionário: " + e.getMessage());
        }
    }

    public void atualizar(Funcionario f) {
        String sql = "UPDATE funcionarios SET nmFuncionario=?, dsFuncao=?, nrSalario=?, dtEntrada=? WHERE idCPF=?";
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, f.getNmFuncionario());
            stmt.setString(2, f.getDsFuncao());
            stmt.setDouble(3, f.getNrSalario());
            stmt.setDate(4, new java.sql.Date(f.getDtEntrada().getTime()));
            stmt.setInt(5, f.getIdCPF());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar funcionário: " + e.getMessage());
        }
    }

    public void deletar(int idCPF) {
        String sql = "DELETE FROM funcionarios WHERE idCPF=?";
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idCPF);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao deletar funcionário: " + e.getMessage());
        }
    }

    public Funcionario buscarPorId(int idCPF) {
        String sql = "SELECT * FROM funcionarios WHERE idCPF=?";
        Funcionario f = null;
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idCPF);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                f = new Funcionario();
                f.setIdCPF(rs.getInt("idCPF"));
                f.setNmFuncionario(rs.getString("nmFuncionario"));
                f.setDsFuncao(rs.getString("dsFuncao"));
                f.setNrSalario(rs.getDouble("nrSalario"));
                f.setDtEntrada(rs.getDate("dtEntrada"));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar funcionário: " + e.getMessage());
        }
        return f;
    }

    public List<Funcionario> listar() {
        List<Funcionario> funcionarios = new ArrayList<>();
        String sql = "SELECT * FROM funcionarios";
        try (Connection conn = Conexao.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Funcionario f = new Funcionario();
                f.setIdCPF(rs.getInt("idCPF"));
                f.setNmFuncionario(rs.getString("nmFuncionario"));
                f.setDsFuncao(rs.getString("dsFuncao"));
                f.setNrSalario(rs.getDouble("nrSalario"));
                f.setDtEntrada(rs.getDate("dtEntrada"));
                funcionarios.add(f);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar funcionários: " + e.getMessage());
        }
        return funcionarios;
    }
}
