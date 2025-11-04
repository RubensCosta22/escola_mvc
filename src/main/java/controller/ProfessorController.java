package controller;

import dao.ProfessorDAO;
import model.Professor;
import java.util.List;

public class ProfessorController {

    private ProfessorDAO professorDAO;

    public ProfessorController() {
        this.professorDAO = new ProfessorDAO();
    }

    public void inserirProfessor(Professor p) {
        professorDAO.inserir(p);
    }

    // CORREÇÃO 1: Adiciona o ID (String) para a chamada do DAO.
    // O ID é necessário para que o DAO saiba qual documento/registro atualizar.
    public void atualizarProfessor(Professor p) {
        // 1. Usa o método correto: getIdProfessor()
        // 2. Converte o resultado de int para String (necessário para o DAO/Firestore)
        String idProfessor = String.valueOf(p.getIdProfessor());
        professorDAO.atualizar(idProfessor, p);
    }

    // CORREÇÃO 2: Converte o ID de int para String antes de passar para o DAO.
    public void deletarProfessor(int idProfessor) {
        String idString = String.valueOf(idProfessor);
        professorDAO.deletar(idString);
    }

    // CORREÇÃO 3: Converte o ID de int para String antes de passar para o DAO.
    public Professor buscarProfessorPorId(int idProfessor) {
        String idString = String.valueOf(idProfessor);
        return professorDAO.buscarPorId(idString);
    }

    public List<Professor> listarProfessores() {
        return professorDAO.listar();
    }
}
