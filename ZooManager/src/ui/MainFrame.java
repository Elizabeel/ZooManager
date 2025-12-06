package ui;

import model.Usuario;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private Usuario usuarioLogado;

    public MainFrame(Usuario usuario) {
        this.usuarioLogado = usuario;
        setTitle("ZooManager - Menu Principal");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        initComponents();
    }

    private void initComponents() {
        JPanel panelMain = new JPanel(new BorderLayout());

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(33, 150, 243));
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel lblTitulo = new JLabel("ZooManager - Sistema de Zoológico");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        topBar.add(lblTitulo, BorderLayout.WEST);

        JLabel lblUsuario = new JLabel("Logado como: " + usuarioLogado.getUsername());
        lblUsuario.setForeground(Color.WHITE);
        topBar.add(lblUsuario, BorderLayout.EAST);

        panelMain.add(topBar, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);

        JButton btnAnimais = new JButton("Gerenciar Animais");
        btnAnimais.setPreferredSize(new Dimension(200, 60));
        btnAnimais.addActionListener(e -> new AnimalFrame(this).setVisible(true));

        gbc.gridx = 0;
        gbc.gridy = 0;
        centerPanel.add(btnAnimais, gbc);

        panelMain.add(centerPanel, BorderLayout.CENTER);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSair = new JButton("Sair");
        btnSair.addActionListener(e -> {
            int op = JOptionPane.showConfirmDialog(this, "Deseja realmente sair?", "Sair", JOptionPane.YES_NO_OPTION);
            if (op == JOptionPane.YES_OPTION) {
                dispose();
                new LoginFrame().setVisible(true);
            }
        });
        footer.add(btnSair);
        panelMain.add(footer, BorderLayout.SOUTH);

        setContentPane(panelMain);
    }
}
