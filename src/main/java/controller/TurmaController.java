package controller;

import dao.TurmaDAO;
import model.Turma;
import java.util.List;

public class TurmaController {

    private TurmaDAO turmaDAO;

    public TurmaController() {
        this.turmaDAO = new TurmaDAO();
    }

    public void inserirTurma(Turma t) {
        turmaDAO.inserir(t);
    }

    public void atualizarTurma(Turma t) {
        turmaDAO.atualizar(t);
    }

    public void deletarTurma(int idTurma) {
        turmaDAO.deletar(idTurma);
    }

    public Turma buscarTurmaPorId(int idTurma) {
        return turmaDAO.buscarPorId(idTurma);
    }

    public List<Turma> listarTurmas() {
        return turmaDAO.listar();
    }
}
