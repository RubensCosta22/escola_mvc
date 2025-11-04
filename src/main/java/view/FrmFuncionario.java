package view;

import javax.swing.*;
import java.awt.*;
import controller.FuncionarioController;
import model.Funcionario;
import java.util.List;
import java.util.Date;

public class FrmFuncionario extends JFrame {

    private JTextField txtCPF, txtNome, txtFuncao, txtSalario, txtEntrada;
    private JButton btnSalvar, btnEditar, btnExcluir, btnPesquisar, btnListar;
    private FuncionarioController controller;

    public FrmFuncionario() {
        controller = new FuncionarioController();
        setTitle("Cadastro de Funcionários");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(7, 2));

        add(new JLabel("CPF:"));
        txtCPF = new JTextField();
        add(txtCPF);

        add(new JLabel("Nome:"));
        txtNome = new JTextField();
        add(txtNome);

        add(new JLabel("Função:"));
        txtFuncao = new JTextField();
        add(txtFuncao);

        add(new JLabel("Salário:"));
        txtSalario = new JTextField();
        add(txtSalario);

        add(new JLabel("Data de Entrada (AAAA-MM-DD):"));
        txtEntrada = new JTextField();
        add(txtEntrada);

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
        Funcionario f = new Funcionario();
        f.setIdCPF(Integer.parseInt(txtCPF.getText()));
        f.setNmFuncionario(txtNome.getText());
        f.setDsFuncao(txtFuncao.getText());
        f.setNrSalario(Double.parseDouble(txtSalario.getText()));
        f.setDtEntrada(java.sql.Date.valueOf(txtEntrada.getText()));
        controller.inserirFuncionario(f);
        JOptionPane.showMessageDialog(this, "Funcionário cadastrado!");
    }

    private void editar() {
        Funcionario f = new Funcionario();
        f.setIdCPF(Integer.parseInt(txtCPF.getText()));
        f.setNmFuncionario(txtNome.getText());
        f.setDsFuncao(txtFuncao.getText());
        f.setNrSalario(Double.parseDouble(txtSalario.getText()));
        f.setDtEntrada(java.sql.Date.valueOf(txtEntrada.getText()));
        controller.atualizarFuncionario(f);
        JOptionPane.showMessageDialog(this, "Funcionário atualizado!");
    }

    private void excluir() {
        controller.deletarFuncionario(Integer.parseInt(txtCPF.getText()));
        JOptionPane.showMessageDialog(this, "Funcionário excluído!");
    }

    private void pesquisar() {
        Funcionario f = controller.buscarFuncionarioPorId(Integer.parseInt(txtCPF.getText()));
        if (f != null) {
            txtNome.setText(f.getNmFuncionario());
            txtFuncao.setText(f.getDsFuncao());
            txtSalario.setText(String.valueOf(f.getNrSalario()));
            txtEntrada.setText(String.valueOf(f.getDtEntrada()));
        } else {
            JOptionPane.showMessageDialog(this, "Funcionário não encontrado!");
        }
    }

    private void listar() {
        List<Funcionario> lista = controller.listarFuncionarios();
        StringBuilder sb = new StringBuilder();
        for (Funcionario f : lista) {
            sb.append(f.getIdCPF()).append(" - ").append(f.getNmFuncionario()).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString());
    }
}
