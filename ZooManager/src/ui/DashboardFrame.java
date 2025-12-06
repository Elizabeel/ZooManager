package ui;

import javax.swing.*;
import java.awt.*;
import java.util.Map;
import dao.AnimalDAO;

public class DashboardFrame extends JFrame {

    private AnimalDAO animalDAO = new AnimalDAO();

    public DashboardFrame() {
        setTitle("Dashboard");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initComponents();

        JButton btnAnimais = new JButton("Gerenciar Animais");
        btnAnimais.addActionListener(e -> new AnimalFrame(this).setVisible(true));

        JPanel topPanel = new JPanel();
        topPanel.add(btnAnimais);
        add(topPanel, BorderLayout.NORTH);

        JPanel chartsPanel = new JPanel(new GridLayout(1, 2));
        chartsPanel.add(new PieChartPanel(animalDAO.getQuantidadePorEspecie()));
        chartsPanel.add(new BarChartPanel(animalDAO.getMediaPesoPorEspecie()));

        add(chartsPanel, BorderLayout.CENTER);
    }

    // ====== GRÁFICO DE PIZZA ======
    class PieChartPanel extends JPanel {
        private Map<String, Integer> data;
        public PieChartPanel(Map<String, Integer> data) {
            this.data = data;
        }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            int total = data.values().stream().reduce(0, Integer::sum);
            if (total == 0) return;

            int startAngle = 0;
            int x = 50, y = 80, width = 250, height = 250;

            Color[] colors = {Color.RED, Color.BLUE, Color.GREEN, Color.ORANGE, Color.MAGENTA, Color.CYAN};
            int colorIndex = 0;

            for (String key : data.keySet()) {
                int v = data.get(key);
                int angle = (int)Math.round((v * 360.0) / total);
                g.setColor(colors[colorIndex++ % colors.length]);
                g.fillArc(x, y, width, height, startAngle, angle);
                startAngle += angle;
            }

            g.setColor(Color.BLACK);
            g.drawString("Animais por Espécie", 120, 40);
        }
    }

    // ====== GRÁFICO DE BARRAS ======
    class BarChartPanel extends JPanel {
        private Map<String, Double> data;
        public BarChartPanel(Map<String, Double> data) {
            this.data = data;
        }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            g.drawString("Peso Médio por Espécie", 120, 40);
            int x = 60;
            int yBase = 350;
            int barWidth = 50;
            int index = 0;

            for (String key : data.keySet()) {
                double avg = data.get(key);
                int height = (int)(avg * 0.4);

                g.setColor(Color.BLUE);
                g.fillRect(x + index * 80, yBase - height, barWidth, height);

                g.setColor(Color.BLACK);
                g.drawString(key, x + index * 80, yBase + 20);

                index++;
            }
        }
    }
}
