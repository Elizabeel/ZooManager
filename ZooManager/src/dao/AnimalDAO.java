package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import database.ConnectionFactory;
import model.Animal;

public class AnimalDAO {

    public void inserir(Animal animal) {
        String sql = "INSERT INTO animais (nome, especie, idade, peso) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, animal.getNome());
            stmt.setString(2, animal.getEspecie());
            stmt.setInt(3, animal.getIdade());
            stmt.setDouble(4, animal.getPeso());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Animal> listarTodos() {
        List<Animal> lista = new ArrayList<>();
        String sql = "SELECT * FROM animais";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Animal a = new Animal(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("especie"),
                        rs.getInt("idade"),
                        rs.getDouble("peso")
                );
                lista.add(a);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public Map<String, Integer> getQuantidadePorEspecie() {
        Map<String, Integer> map = new HashMap<>();
        String sql = "SELECT especie, COUNT(*) AS quantidade FROM animais GROUP BY especie";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                map.put(rs.getString("especie"), rs.getInt("quantidade"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return map;
    }

    public Map<String, Double> getMediaPesoPorEspecie() {
        Map<String, Double> map = new HashMap<>();
        String sql = "SELECT especie, AVG(peso) AS media FROM animais GROUP BY especie";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                map.put(rs.getString("especie"), rs.getDouble("media"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return map;
    }
}
