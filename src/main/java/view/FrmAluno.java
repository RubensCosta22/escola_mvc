package view;

import javax.swing.*;
import java.awt.*;
import dao.AlunoDAO;
import model.Aluno;
import java.util.Date;

public class FrmAluno extends JFrame {

    private JTextField txtId, txtNome, txtRG, txtSexo, txtEndereco, txtSemestre, txtStatus, txtTurma;
    private JButton btnSalvar, btnListar, btnEditar, btnExcluir, btnPesquisar;

    public FrmAluno() {
        setTitle("Cadastro de Aluno");
        setSize(450, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(10, 2));

        add(new JLabel("Matrícula:"));
        txtId = new JTextField();
        add(txtId);

        add(new JLabel("Nome:"));
        txtNome = new JTextField();
        add(txtNome);

        add(new JLabel("RG:"));
        txtRG = new JTextField();
        add(txtRG);

        add(new JLabel("Sexo (M/F):"));
        txtSexo = new JTextField();
        add(txtSexo);

        add(new JLabel("Endereço:"));
        txtEndereco = new JTextField();
        add(txtEndereco);

        add(new JLabel("Semestre:"));
        txtSemestre = new JTextField();
        add(txtSemestre);

        add(new JLabel("Status:"));
        txtStatus = new JTextField();
        add(txtStatus);

        add(new JLabel("Turma (ID):"));
        txtTurma = new JTextField();
        add(txtTurma);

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

        // Ações dos botões
        btnSalvar.addActionListener(e -> salvarAluno());
        btnEditar.addActionListener(e -> editarAluno());
        btnExcluir.addActionListener(e -> excluirAluno());
        btnPesquisar.addActionListener(e -> pesquisarAluno());
        btnListar.addActionListener(e -> listarAlunos());
    }

    private void salvarAluno() {
        try {
            Aluno a = new Aluno();
            a.setIdMatricula(Integer.parseInt(txtId.getText()));
            a.setNmNome(txtNome.getText());
            a.setNrRG(Integer.parseInt(txtRG.getText()));
            a.setDsSexo(String.valueOf(txtSexo.getText().charAt(0)));
            a.setDtNasc(new Date());
            a.setNmEndereco(txtEndereco.getText());
            a.setNrSemestre(Integer.parseInt(txtSemestre.getText()));
            a.setDsStatusAluno(txtStatus.getText());
            a.setIdTurma(Integer.parseInt(txtTurma.getText()));

            new AlunoDAO().inserir(a);
            JOptionPane.showMessageDialog(this, "Aluno salvo com sucesso!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void editarAluno() {
        try {
            Aluno a = new Aluno();
            a.setIdMatricula(Integer.parseInt(txtId.getText()));
            a.setNmNome(txtNome.getText());
            a.setNrRG(Integer.parseInt(txtRG.getText()));
            a.setDsSexo(String.valueOf(txtSexo.getText().charAt(0)));
            a.setDtNasc(new Date());
            a.setNmEndereco(txtEndereco.getText());
            a.setNrSemestre(Integer.parseInt(txtSemestre.getText()));
            a.setDsStatusAluno(txtStatus.getText());
            a.setIdTurma(Integer.parseInt(txtTurma.getText()));

            new AlunoDAO().atualizar(a);
            JOptionPane.showMessageDialog(this, "Aluno atualizado com sucesso!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao atualizar: " + ex.getMessage());
        }
    }

    private void excluirAluno() {
        try {
            int id = Integer.parseInt(txtId.getText());
            new AlunoDAO().deletar(id);
            JOptionPane.showMessageDialog(this, "Aluno excluído com sucesso!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao excluir: " + ex.getMessage());
        }
    }

    private void pesquisarAluno() {
        try {
            int id = Integer.parseInt(txtId.getText());
            Aluno a = new AlunoDAO().buscarPorId(id);
            if (a != null) {
                txtNome.setText(a.getNmNome());
                txtRG.setText(String.valueOf(a.getNrRG()));
                txtSexo.setText(String.valueOf(a.getDsSexo()));
                txtEndereco.setText(a.getNmEndereco());
                txtSemestre.setText(String.valueOf(a.getNrSemestre()));
                txtStatus.setText(a.getDsStatusAluno());
                txtTurma.setText(String.valueOf(a.getIdTurma()));
                JOptionPane.showMessageDialog(this, "Aluno encontrado!");
            } else {
                JOptionPane.showMessageDialog(this, "Aluno não encontrado!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void listarAlunos() {
        var alunos = new AlunoDAO().listar();
        StringBuilder sb = new StringBuilder();
        for (Aluno a : alunos) {
            sb.append(a.getIdMatricula()).append(" - ").append(a.getNmNome()).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString());
    }
}
