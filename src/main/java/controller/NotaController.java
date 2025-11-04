package controller;

import dao.NotaDAO;
import model.Nota;
import java.util.List;

public class NotaController {

    private NotaDAO notaDAO;

    public NotaController() {
        this.notaDAO = new NotaDAO();
    }

    public void inserirNota(Nota n) {
        notaDAO.inserir(n);
    }

    public void atualizarNota(Nota n) {
        notaDAO.atualizar(n);
    }

    public void deletarNota(int idNota) {
        notaDAO.deletar(idNota);
    }

    public Nota buscarNotaPorId(int idNota) {
        return notaDAO.buscarPorId(idNota);
    }

    public List<Nota> listarNotas() {
        return notaDAO.listar();
    }
}
