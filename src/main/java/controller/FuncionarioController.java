package controller;

import dao.FuncionarioDAO;
import model.Funcionario;
import java.util.List;

public class FuncionarioController {

    private FuncionarioDAO funcionarioDAO;

    public FuncionarioController() {
        this.funcionarioDAO = new FuncionarioDAO();
    }

    public void inserirFuncionario(Funcionario f) {
        funcionarioDAO.inserir(f);
    }

    public void atualizarFuncionario(Funcionario f) {
        funcionarioDAO.atualizar(f);
    }

    public void deletarFuncionario(int idCPF) {
        funcionarioDAO.deletar(idCPF);
    }

    public Funcionario buscarFuncionarioPorId(int idCPF) {
        return funcionarioDAO.buscarPorId(idCPF);
    }

    public List<Funcionario> listarFuncionarios() {
        return funcionarioDAO.listar();
    }
}
