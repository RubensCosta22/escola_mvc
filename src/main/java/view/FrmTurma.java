package view;

import javax.swing.*;
import java.awt.*;
import controller.TurmaController;
import model.Turma;
import java.util.List;

public class FrmTurma extends JFrame {

    private JTextField txtId, txtNome, txtCurso, txtPeriodo, txtSemestre, txtProfessor;
    private JButton btnSalvar, btnEditar, btnExcluir, btnPesquisar, btnListar;
    private TurmaController controller;

    public FrmTurma() {
        controller = new TurmaController();
        setTitle("Cadastro de Turmas");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(7, 2));

        add(new JLabel("ID Turma:"));
        txtId = new JTextField();
        add(txtId);

        add(new JLabel("Nome da Turma:"));
        txtNome = new JTextField();
        add(txtNome);

        add(new JLabel("Curso:"));
        txtCurso = new JTextField();
        add(txtCurso);

        add(new JLabel("Período:"));
        txtPeriodo = new JTextField();
        add(txtPeriodo);

        add(new JLabel("Semestre:"));
        txtSemestre = new JTextField();
        add(txtSemestre);

        add(new JLabel("ID Professor:"));
        txtProfessor = new JTextField();
        add(txtProfessor);

        btnSalvar = new JButton("Salvar");
        btnEditar = new JButton("Editar");
        btnExcluir = new JButton("Excluir");
        btnPesquisar = new JButton("Pesquisar");
        btnListar = new JButton("Listar");

        add(btnSalvar);
        add(btnEditar);
        add(btnExcluir);
        add(btnPesquisar);
        add(btnListar);

        btnSalvar.addActionListener(e -> salvar());
        btnEditar.addActionListener(e -> editar());
        btnExcluir.addActionListener(e -> excluir());
        btnPesquisar.addActionListener(e -> pesquisar());
        btnListar.addActionListener(e -> listar());
    }

    private void salvar() {
        Turma t = new Turma();
        t.setIdTurma(Integer.parseInt(txtId.getText()));
        t.setNmTurma(txtNome.getText());
        t.setNmCurso(txtCurso.getText());
        t.setDsPeriodo(txtPeriodo.getText());
        t.setNrSemestre(Integer.parseInt(txtSemestre.getText()));
        t.setIdProfessor(Integer.parseInt(txtProfessor.getText()));
        controller.inserirTurma(t);
        JOptionPane.showMessageDialog(this, "Turma salva com sucesso!");
    }

    private void editar() {
        Turma t = new Turma();
        t.setIdTurma(Integer.parseInt(txtId.getText()));
        t.setNmTurma(txtNome.getText());
        t.setNmCurso(txtCurso.getText());
        t.setDsPeriodo(txtPeriodo.getText());
        t.setNrSemestre(Integer.parseInt(txtSemestre.getText()));
        t.setIdProfessor(Integer.parseInt(txtProfessor.getText()));
        controller.atualizarTurma(t);
        JOptionPane.showMessageDialog(this, "Turma atualizada!");
    }

    private void excluir() {
        controller.deletarTurma(Integer.parseInt(txtId.getText()));
        JOptionPane.showMessageDialog(this, "Turma excluída com sucesso!");
    }

    private void pesquisar() {
        Turma t = controller.buscarTurmaPorId(Integer.parseInt(txtId.getText()));
        if (t != null) {
            txtNome.setText(t.getNmTurma());
            txtCurso.setText(t.getNmCurso());
            txtPeriodo.setText(t.getDsPeriodo());
            txtSemestre.setText(String.valueOf(t.getNrSemestre()));
            txtProfessor.setText(String.valueOf(t.getIdProfessor()));
        } else {
            JOptionPane.showMessageDialog(this, "Turma não encontrada!");
        }
    }

    private void listar() {
        List<Turma> lista = controller.listarTurmas();
        StringBuilder sb = new StringBuilder();
        for (Turma t : lista) {
            sb.append(t.getIdTurma()).append(" - ").append(t.getNmTurma()).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString());
    }
}
