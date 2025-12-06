package ui;

import dao.AnimalDAO;
import model.Animal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;

public class AnimalFrame extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtNome, txtEspecie, txtIdade, txtPeso;
    private final AnimalDAO animalDAO = new AnimalDAO();

    public AnimalFrame(JFrame owner) {

        setTitle("Gerenciar Animais");
        setSize(850, 550);
        setLocationRelativeTo(owner);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new Object[]{"ID", "Nome", "Espécie", "Idade", "Peso"}, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(6, 2));
        txtNome = new JTextField();
        txtEspecie = new JTextField();
        txtIdade = new JTextField();
        txtPeso = new JTextField();

        form.add(new JLabel("Nome:")); form.add(txtNome);
        form.add(new JLabel("Espécie:")); form.add(txtEspecie);
        form.add(new JLabel("Idade:")); form.add(txtIdade);
        form.add(new JLabel("Peso:")); form.add(txtPeso);

        JButton btnNovo = new JButton("Novo");
        JButton btnSalvar = new JButton("Salvar");
        JButton btnExcluir = new JButton("Excluir");
        JButton btnImportar = new JButton("Importar CSV");
        JButton btnExportar = new JButton("Exportar CSV");

        form.add(btnNovo);
        form.add(btnSalvar);
        form.add(btnExcluir);
        form.add(btnImportar);
        form.add(btnExportar);

        add(form, BorderLayout.SOUTH);

        carregarTabela();

        btnNovo.addActionListener(e -> limparCampos());
        btnSalvar.addActionListener(e -> salvarAnimal());
        btnExcluir.addActionListener(e -> excluirAnimal());
        btnImportar.addActionListener(e -> importarCSV());
        btnExportar.addActionListener(e -> exportarCSV());
    }

    private void carregarTabela() {
        tableModel.setRowCount(0);
        for (Animal a : animalDAO.listarTodos()) {
            tableModel.addRow(new Object[]{a.getId(), a.getNome(), a.getEspecie(), a.getIdade(), a.getPeso()});
        }
    }

    private void salvarAnimal() {
        try {
            Animal a = new Animal(
                    txtNome.getText(),
                    txtEspecie.getText(),
                    Integer.parseInt(txtIdade.getText()),
                    Double.parseDouble(txtPeso.getText())
            );
            animalDAO.inserir(a);
            carregarTabela();
            limparCampos();
            JOptionPane.showMessageDialog(this, "Animal cadastrado!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar!\n" + e.getMessage());
        }
    }

    private void excluirAnimal() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            int id = (int) tableModel.getValueAt(row, 0);
            animalDAO.excluir(id);
            carregarTabela();
        }
    }

    private void limparCampos() {
        txtNome.setText("");
        txtEspecie.setText("");
        txtIdade.setText("");
        txtPeso.setText("");
        txtNome.requestFocus();
    }

    private void importarCSV() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Selecione o arquivo CSV");

        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try (BufferedReader br = new BufferedReader(new FileReader(chooser.getSelectedFile()))) {

                String line;
                br.readLine(); // Ignora cabeçalho

                while ((line = br.readLine()) != null) {
                    String[] data = line.split(",");

                    Animal a = new Animal(
                            data[0],
                            data[1],
                            Integer.parseInt(data[2]),
                            Double.parseDouble(data[3])
                    );

                    animalDAO.inserir(a);
                }
                carregarTabela();
                JOptionPane.showMessageDialog(this, "Importado com sucesso!");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro ao importar CSV: " + e.getMessage());
            }
        }
    }

    private void exportarCSV() {
        JOptionPane.showMessageDialog(this, "Exportar CSV será implementado após o upload.");
    }
}
