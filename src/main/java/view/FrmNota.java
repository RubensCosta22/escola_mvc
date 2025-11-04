package view;

import javax.swing.*;
import java.awt.*;
import controller.NotaController;
import model.Nota;
import java.util.List;

public class FrmNota extends JFrame {

    private JTextField txtId, txtNota, txtSemestre, txtProfessor;
    private JButton btnSalvar, btnEditar, btnExcluir, btnPesquisar, btnListar;
    private NotaController controller;

    public FrmNota() {
        controller = new NotaController();
        setTitle("Cadastro de Notas");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(6, 2));

        add(new JLabel("ID Nota:"));
        txtId = new JTextField();
        add(txtId);

        add(new JLabel("Nota:"));
        txtNota = new JTextField();
        add(txtNota);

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
        Nota n = new Nota();
        n.setIdNota(Integer.parseInt(txtId.getText()));
        n.setNrNota(Double.parseDouble(txtNota.getText()));
        n.setNrSemestre(Integer.parseInt(txtSemestre.getText()));
        n.setIdProfessor(Integer.parseInt(txtProfessor.getText()));
        controller.inserirNota(n);
        JOptionPane.showMessageDialog(this, "Nota salva!");
    }

    private void editar() {
        Nota n = new Nota();
        n.setIdNota(Integer.parseInt(txtId.getText()));
        n.setNrNota(Double.parseDouble(txtNota.getText()));
        n.setNrSemestre(Integer.parseInt(txtSemestre.getText()));
        n.setIdProfessor(Integer.parseInt(txtProfessor.getText()));
        controller.atualizarNota(n);
        JOptionPane.showMessageDialog(this, "Nota atualizada!");
    }

    private void excluir() {
        controller.deletarNota(Integer.parseInt(txtId.getText()));
        JOptionPane.showMessageDialog(this, "Nota excluída!");
    }

    private void pesquisar() {
        Nota n = controller.buscarNotaPorId(Integer.parseInt(txtId.getText()));
        if (n != null) {
            txtNota.setText(String.valueOf(n.getNrNota()));
            txtSemestre.setText(String.valueOf(n.getNrSemestre()));
            txtProfessor.setText(String.valueOf(n.getIdProfessor()));
        } else {
            JOptionPane.showMessageDialog(this, "Nota não encontrada!");
        }
    }

    private void listar() {
        List<Nota> lista = controller.listarNotas();
        StringBuilder sb = new StringBuilder();
        for (Nota n : lista) {
            sb.append(n.getIdNota()).append(" - ").append(n.getNrNota()).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString());
    }
}
