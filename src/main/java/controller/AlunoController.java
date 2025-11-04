package controller;

import dao.AlunoDAO;
import model.Aluno;
import java.util.List;

public class AlunoController {

    private AlunoDAO alunoDAO;

    public AlunoController() {
        this.alunoDAO = new AlunoDAO();
    }

    // 🔹 Cadastrar novo aluno
    public void inserirAluno(Aluno aluno) {
        alunoDAO.inserir(aluno);
    }

    // 🔹 Atualizar aluno existente
    public void atualizarAluno(Aluno aluno) {
        alunoDAO.atualizar(aluno);
    }

    // 🔹 Excluir aluno
    public void deletarAluno(int idMatricula) {
        alunoDAO.deletar(idMatricula);
    }

    // 🔹 Buscar aluno específico
    public Aluno buscarAlunoPorId(int idMatricula) {
        return alunoDAO.buscarPorId(idMatricula);
    }

    // 🔹 Listar todos os alunos
    public List<Aluno> listarAlunos() {
        return alunoDAO.listar();
    }
}
