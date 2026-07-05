package model.entity;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;
import model.beans.client;


public class clientDAO {
    private static Connection connection;
    public clientDAO() {
        connection = connexion.getInstance();
    }
    public void ajouterClient(client client) throws SQLException {
        try {
            String query = "INSERT INTO client VALUES (?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, client.getIdclient());
            statement.setString(2, client.getNom());
            statement.setString(3, client.getPrenom());
            statement.setDouble(4, client.getCredit());
            statement.executeUpdate();
        } catch (SQLException e1) {
            JOptionPane.showMessageDialog(null, "Error occurred while inserting data: " + e1.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    public void supprimerClient(int id) throws SQLException {
        String query = "DELETE FROM client WHERE id_client = ?";
        PreparedStatement statement = connection.prepareStatement(query);
        statement.setInt(1, id);
        statement.executeUpdate();
    }


    public void modifierClient(client client) throws SQLException {
        StringBuilder query = new StringBuilder("UPDATE client SET ");
        List<Object> params = new ArrayList<>();

        if (client.getNom() != null && !client.getNom().isEmpty()) {
            query.append("nom = ?, ");
            params.add(client.getNom());
        }
        if (client.getPrenom() != null && !client.getPrenom().isEmpty()) {
            query.append("prenom = ?, ");
            params.add(client.getPrenom());
        }
        if (client.getCredit() >= 0) {
            query.append("credit = ?, ");
            params.add(client.getCredit());
        }


        if (params.isEmpty()) {
            throw new IllegalArgumentException("Aucune donnée à mettre à jour !");
        }
        query.setLength(query.length() - 2);
        query.append(" WHERE id_client = ?");
        params.add(client.getIdclient());

        PreparedStatement statement = connection.prepareStatement(query.toString());

        for (int i = 0; i < params.size(); i++) {
            Object param = params.get(i);
            if (param instanceof String) {
                statement.setString(i + 1, (String) param);
            } else if (param instanceof Double) {
                statement.setDouble(i + 1, (Double) param);
            } else if (param instanceof Integer) {
                statement.setInt(i + 1, (Integer) param);
            }
        }

        statement.executeUpdate();
    }

    public client trouverClient(int id) throws SQLException {
        String query = "SELECT * FROM client WHERE id_client = ?";
        PreparedStatement statement = connection.prepareStatement(query);
        statement.setInt(1, id);
        ResultSet resultSet = statement.executeQuery();
        if (resultSet.next()) {
            String nom = resultSet.getString("nom");
            String prenom = resultSet.getString("prenom");
            double credit = resultSet.getDouble("credit");

            return new client(id, nom, prenom, credit);
        }
        return null;
    }
    public List<client> listerClients() throws SQLException {
        String query = "SELECT * FROM client";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(query);
        List<client> clients = new ArrayList<>();
        while (resultSet.next()) {
            int id = resultSet.getInt("id_client");
            String nom = resultSet.getString("nom");
            String prenom = resultSet.getString("prenom");
            double credit = resultSet.getDouble("credit");
            client clientN = new client(id, nom, prenom, credit);;
            clients.add(clientN);
        }
        return clients;
    }

}
