package ui;

import javax.swing.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        setTitle("Login");
        setSize(300, 160);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTextField txtUser = new JTextField();
        JPasswordField txtPass = new JPasswordField();
        JButton btnLogin = new JButton("Entrar");

        setLayout(new java.awt.GridLayout(3, 2));
        add(new JLabel("Usuário:")); add(txtUser);
        add(new JLabel("Senha:")); add(txtPass);
        add(btnLogin);

        btnLogin.addActionListener(e -> {
            if (txtUser.getText().equals("admin") && txtPass.getText().equals("admin")) {
                dispose();
                new DashboardFrame().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Login inválido!");
            }
        });
;
    }
}
