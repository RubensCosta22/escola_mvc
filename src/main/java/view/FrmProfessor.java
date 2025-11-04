package view;

import javax.swing.*;
import java.awt.*;
import controller.ProfessorController;
import model.Professor;
import java.util.List;

public class FrmProfessor extends JFrame {

    private JTextField txtId, txtDisciplina, txtPeriodo, txtCPF;
    private JButton btnSalvar, btnEditar, btnExcluir, btnPesquisar, btnListar;
    private ProfessorController controller;

    public FrmProfessor() {
        controller = new ProfessorController();
        setTitle("Cadastro de Professor");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(6, 2));

        add(new JLabel("ID Professor:"));
        txtId = new JTextField();
        add(txtId);

        add(new JLabel("Disciplina:"));
        txtDisciplina = new JTextField();
        add(txtDisciplina);

        add(new JLabel("Período:"));
        txtPeriodo = new JTextField();
        add(txtPeriodo);

        add(new JLabel("CPF (Funcionário):"));
        txtCPF = new JTextField();
        add(txtCPF);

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
        Professor p = new Professor();
        p.setIdProfessor(Integer.parseInt(txtId.getText()));
        p.setNmDisciplina(txtDisciplina.getText());
        p.setDsPeriodo(txtPeriodo.getText());
        p.setIdCPF(Integer.parseInt(txtCPF.getText()));
        controller.inserirProfessor(p);
        JOptionPane.showMessageDialog(this, "Professor salvo com sucesso!");
    }

    private void editar() {
        Professor p = new Professor();
        p.setIdProfessor(Integer.parseInt(txtId.getText()));
        p.setNmDisciplina(txtDisciplina.getText());
        p.setDsPeriodo(txtPeriodo.getText());
        p.setIdCPF(Integer.parseInt(txtCPF.getText()));
        controller.atualizarProfessor(p);
        JOptionPane.showMessageDialog(this, "Professor atualizado com sucesso!");
    }

    private void excluir() {
        controller.deletarProfessor(Integer.parseInt(txtId.getText()));
        JOptionPane.showMessageDialog(this, "Professor excluído com sucesso!");
    }

    private void pesquisar() {
        Professor p = controller.buscarProfessorPorId(Integer.parseInt(txtId.getText()));
        if (p != null) {
            txtDisciplina.setText(p.getNmDisciplina());
            txtPeriodo.setText(p.getDsPeriodo());
            txtCPF.setText(String.valueOf(p.getIdCPF()));
        } else {
            JOptionPane.showMessageDialog(this, "Professor não encontrado!");
        }
    }

    private void listar() {
        List<Professor> lista = controller.listarProfessores();
        StringBuilder sb = new StringBuilder();
        for (Professor p : lista) {
            sb.append(p.getIdProfessor()).append(" - ").append(p.getNmDisciplina()).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString());
    }
}
