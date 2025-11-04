package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FrmMenuPrincipal extends JFrame {

    private JButton btnAlunos, btnProfessores, btnTurmas, btnFuncionarios, btnNotas, btnSair;

    public FrmMenuPrincipal() {
        setTitle("Sistema Escolar - Menu Principal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Painel de título
        JLabel lblTitulo = new JLabel("📚 SISTEMA ESCOLAR", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(lblTitulo, BorderLayout.NORTH);

        // Painel central com botões
        JPanel painelCentral = new JPanel(new GridLayout(2, 3, 25, 25));
        painelCentral.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        painelCentral.setBackground(new Color(245, 247, 250));

        btnAlunos = criarBotao("👨‍🎓 Alunos");
        btnProfessores = criarBotao("👩‍🏫 Professores");
        btnTurmas = criarBotao("🏫 Turmas");
        btnFuncionarios = criarBotao("🧑‍💼 Funcionários");
        btnNotas = criarBotao("📘 Notas");
        btnSair = criarBotao("🚪 Sair");

        painelCentral.add(btnAlunos);
        painelCentral.add(btnProfessores);
        painelCentral.add(btnTurmas);
        painelCentral.add(btnFuncionarios);
        painelCentral.add(btnNotas);
        painelCentral.add(btnSair);

        add(painelCentral, BorderLayout.CENTER);

        // Ações dos botões
        btnAlunos.addActionListener(e -> new FrmAluno().setVisible(true));
        btnProfessores.addActionListener(e -> new FrmProfessor().setVisible(true));
        btnTurmas.addActionListener(e -> new FrmTurma().setVisible(true));
        btnFuncionarios.addActionListener(e -> new FrmFuncionario().setVisible(true));
        btnNotas.addActionListener(e -> new FrmNota().setVisible(true));
        btnSair.addActionListener(e -> System.exit(0));
    }

    private JButton criarBotao(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Segoe UI", Font.BOLD, 16));
        botao.setBackground(new Color(66, 135, 245));
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setOpaque(true);

        // Efeito hover
        botao.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                botao.setBackground(new Color(45, 110, 210));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                botao.setBackground(new Color(66, 135, 245));
            }
        });
        return botao;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmMenuPrincipal().setVisible(true));
    }
}
