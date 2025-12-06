package ui;

import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {
        setTitle("ZooManager");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JButton btnAnimais = new JButton("Gerenciar Animais");
        btnAnimais.addActionListener(e -> new AnimalFrame(this).setVisible(true));

        JButton btnDashboard = new JButton("Dashboard");
        DashboardFrame dash = new DashboardFrame();
        dash.setVisible(true);


        add(btnAnimais);
        add(btnDashboard);
    }
}
