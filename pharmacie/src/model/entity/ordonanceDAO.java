package model.entity;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

import Controller.OrdC;
import model.beans.ligne_ord;
import model.beans.ordonnance;

public class ordonanceDAO {
    private static Connection connection;

    public ordonanceDAO() {
        connection = connexion.getInstance();
    }

    public void ajouterOrd(ordonnance ordonnance, ligne_ord ligne) throws SQLException {
        try {
            if (trouverOrd(ordonnance.getId_ordonnance()) == null) {
                String query = "INSERT INTO ordonnance (Id_ordonnance, id_client) VALUES (?, ?)";
                PreparedStatement statement = connection.prepareStatement(query);
                statement.setInt(1, ordonnance.getId_ordonnance());
                statement.setInt(2, ordonnance.getIdclient());
                statement.executeUpdate();
            }

            String query1 = "INSERT INTO ligne_ord (Id_medicament, Id_ordonnance, quantite) VALUES (?, ?, ?)";
            PreparedStatement statement1 = connection.prepareStatement(query1);
            statement1.setInt(1, ligne.getId_medicament());
            statement1.setInt(2, ligne.getId_ordonnance());
            statement1.setInt(3, ligne.getQuantité());
            statement1.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de l'insertion : " + e.getMessage(),
                    "Erreur base de données", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void supprimerOrd(int id) throws SQLException {
        String query1 = "DELETE FROM ligne_ord WHERE Id_ordonnance = ?";
        String query = "DELETE FROM ordonnance WHERE Id_ordonnance = ?";

        PreparedStatement statement1 = connection.prepareStatement(query1);
        PreparedStatement statement = connection.prepareStatement(query);

        statement1.setInt(1, id);
        statement1.executeUpdate();

        statement.setInt(1, id);
        statement.executeUpdate();
    }

    public void modifierOrd(ordonnance ordonnance, ligne_ord ligne) throws SQLException {
        // Mise à jour de l'ordonnance (si des champs sont valides)
        StringBuilder queryOrd = new StringBuilder("UPDATE ordonnance SET ");
        List<Object> paramsOrd = new ArrayList<>();

        if (ordonnance.getIdclient() > 0) {
            queryOrd.append("id_client = ?, ");
            paramsOrd.add(ordonnance.getIdclient());
        }

        if (!paramsOrd.isEmpty()) {
            queryOrd.setLength(queryOrd.length() - 2); // Supprimer la virgule finale
            queryOrd.append(" WHERE Id_ordonnance = ?");
            paramsOrd.add(ordonnance.getId_ordonnance());

            PreparedStatement stmtOrd = connection.prepareStatement(queryOrd.toString());
            for (int i = 0; i < paramsOrd.size(); i++) {
                stmtOrd.setObject(i + 1, paramsOrd.get(i));
            }
            stmtOrd.executeUpdate();
        }

        // Mise à jour de la ligne_ord (si des champs sont valides)
        StringBuilder queryLigne = new StringBuilder("UPDATE ligne_ord SET ");
        List<Object> paramsLigne = new ArrayList<>();

        if (ligne.getId_medicament() > 0) {
            queryLigne.append("Id_medicament = ?, ");
            paramsLigne.add(ligne.getId_medicament());
        }

        if (ligne.getQuantité() >= 0) {
            queryLigne.append("quantite = ?, ");
            paramsLigne.add(ligne.getQuantité());
        }

        if (!paramsLigne.isEmpty()) {
            queryLigne.setLength(queryLigne.length() - 2); // Supprimer la virgule finale
            queryLigne.append(" WHERE Id_ordonnance = ?");
            paramsLigne.add(ligne.getId_ordonnance());

            PreparedStatement stmtLigne = connection.prepareStatement(queryLigne.toString());
            for (int i = 0; i < paramsLigne.size(); i++) {
                stmtLigne.setObject(i + 1, paramsLigne.get(i));
            }
            stmtLigne.executeUpdate();
        }

        // Si aucun champ à mettre à jour
        if (paramsOrd.isEmpty() && paramsLigne.isEmpty()) {
            throw new IllegalArgumentException("Aucune donnée à mettre à jour !");
        }
    }


    public ordonnance trouverOrd(int id) throws SQLException {
        String query = "SELECT * FROM ordonnance WHERE Id_ordonnance = ?";
        PreparedStatement statement = connection.prepareStatement(query);
        statement.setInt(1, id);
        ResultSet resultSet = statement.executeQuery();

        if (resultSet.next()) {
            int idClient = resultSet.getInt("id_client");
            return new ordonnance(id, idClient);
        }
        return null;
    }

    public static List<OrdC> listerOrdonnances() throws SQLException {
        String query = "SELECT * FROM ordonnance O JOIN ligne_ord L ON L.Id_ordonnance = O.Id_ordonnance";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(query);

        List<OrdC> ordonnances = new ArrayList<>();

        while (resultSet.next()) {
            int idMedicament = resultSet.getInt("Id_medicament");
            int idClient = resultSet.getInt("id_client");
            int quantite = resultSet.getInt("quantite");
            int idOrdonnance = resultSet.getInt("Id_ordonnance");

            OrdC ordonnance = new OrdC(idOrdonnance, idClient, idMedicament, quantite);
            ordonnances.add(ordonnance);
        }

        return ordonnances;
    }
}
