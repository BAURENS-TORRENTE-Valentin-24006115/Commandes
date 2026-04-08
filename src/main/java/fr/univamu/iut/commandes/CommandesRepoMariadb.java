package fr.univamu.iut.commandes;

import java.io.Closeable;
import java.sql.*;
import java.util.ArrayList;

/**
 * Classe permettant d'accéder aux commandes stockées dans une base de données Mariadb
 */
public class CommandesRepoMariadb implements CommandesRepoInterface, Closeable {

    /**
     * Accès à la base de données (session)
     */
    protected Connection dbConnection;

    /**
     * Constructeur de la classe
     * @param infoConnection chaîne de caractères avec les informations de connexion
     * @param user chaîne de caractères contenant l'identifiant de connexion à la base de données
     * @param pwd chaîne de caractères contenant le mot de passe à utiliser
     */
    public CommandesRepoMariadb(String infoConnection, String user, String pwd) throws java.sql.SQLException, java.lang.ClassNotFoundException {
        Class.forName("org.mariadb.jdbc.Driver");
        dbConnection = DriverManager.getConnection(infoConnection, user, pwd);
    }

    @Override
    public void close() {
        try {
            dbConnection.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    @Override
    public Commandes getCommandes(int id) {
        Commandes selectedCommandes = null;

        String query = "SELECT * FROM commandes WHERE id=?";

        try (PreparedStatement ps = dbConnection.prepareStatement(query)) {
            ps.setInt(1, id);

            ResultSet result = ps.executeQuery();

            if (result.next()) {
                int abonne_id = result.getInt("abonne_id");
                String date_commande = result.getString("date_commande");
                String adresse_livraison = result.getString("adresse_livraison");
                String date_livraison = result.getString("date_livraison");
                double prix_total = result.getDouble("prix_total");

                selectedCommandes = new Commandes();
                selectedCommandes.setId(id);
                selectedCommandes.setAbonne_id(abonne_id);
                selectedCommandes.setDate_commande(date_commande);
                selectedCommandes.setAdresse_livraison(adresse_livraison);
                selectedCommandes.setDate_livraison(date_livraison);
                selectedCommandes.setPrix_total(prix_total);

                // Charger les lignes de commande
                ArrayList<LignesCommande> lignes = getLignesCommande(id);
                selectedCommandes.setLignes(lignes);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return selectedCommandes;
    }

    @Override
    public ArrayList<Commandes> getAllCommandes() {
        ArrayList<Commandes> listCommandess = new ArrayList<>();

        String query = "SELECT * FROM commandes";

        try (PreparedStatement ps = dbConnection.prepareStatement(query)) {
            ResultSet result = ps.executeQuery();

            while (result.next()) {
                int id = result.getInt("id");
                int abonne_id = result.getInt("abonne_id");
                String date_commande = result.getString("date_commande");
                String adresse_livraison = result.getString("adresse_livraison");
                String date_livraison = result.getString("date_livraison");
                double prix_total = result.getDouble("prix_total");

                Commandes currentCommandes = new Commandes();
                currentCommandes.setId(id);
                currentCommandes.setAbonne_id(abonne_id);
                currentCommandes.setDate_commande(date_commande);
                currentCommandes.setAdresse_livraison(adresse_livraison);
                currentCommandes.setDate_livraison(date_livraison);
                currentCommandes.setPrix_total(prix_total);

                // Charger les lignes de commande
                ArrayList<LignesCommande> lignes = getLignesCommande(id);
                currentCommandes.setLignes(lignes);

                listCommandess.add(currentCommandes);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listCommandess;
    }

    @Override
    public boolean createCommandes(Commandes commande) {
        String query = "INSERT INTO commandes (id, abonne_id, date_commande, adresse_livraison, date_livraison, prix_total) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = dbConnection.prepareStatement(query)) {
            ps.setInt(1, commande.getId());
            ps.setInt(2, commande.getAbonne_id());
            ps.setString(3, commande.getDate_commande());
            ps.setString(4, commande.getAdresse_livraison());
            ps.setString(5, commande.getDate_livraison());
            ps.setDouble(6, commande.getPrix_total());

            int nbRowModified = ps.executeUpdate();
            return nbRowModified > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean updateCommandes(int id, Commandes commande) {
        String query = "UPDATE commandes SET abonne_id=?, date_commande=?, adresse_livraison=?, date_livraison=?, prix_total=? WHERE id=?";

        try (PreparedStatement ps = dbConnection.prepareStatement(query)) {
            ps.setInt(1, commande.getAbonne_id());
            ps.setString(2, commande.getDate_commande());
            ps.setString(3, commande.getAdresse_livraison());
            ps.setString(4, commande.getDate_livraison());
            ps.setDouble(5, commande.getPrix_total());
            ps.setInt(6, id);

            int nbRowModified = ps.executeUpdate();
            return nbRowModified > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean deleteCommandes(int id) {
        String query = "DELETE FROM commandes WHERE id=?";

        try (PreparedStatement ps = dbConnection.prepareStatement(query)) {
            ps.setInt(1, id);

            int nbRowModified = ps.executeUpdate();
            return nbRowModified > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ArrayList<LignesCommande> getLignesCommande(int commande_id) {
        ArrayList<LignesCommande> listLignes = new ArrayList<>();

        String query = "SELECT * FROM lignes_commande WHERE commande_id=?";

        try (PreparedStatement ps = dbConnection.prepareStatement(query)) {
            ps.setInt(1, commande_id);

            ResultSet result = ps.executeQuery();

            while (result.next()) {
                int id = result.getInt("id");
                int menu_id = result.getInt("menu_id");
                String menu_nom = result.getString("menu_nom");
                int quantite = result.getInt("quantite");
                double prix_unitaire = result.getDouble("prix_unitaire");
                double prix_ligne = result.getDouble("prix_ligne");

                LignesCommande currentLigne = new LignesCommande(id, commande_id, menu_id, menu_nom, quantite, prix_unitaire);
                currentLigne.setPrix_ligne(prix_ligne);

                listLignes.add(currentLigne);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listLignes;
    }

    @Override
    public boolean createLignesCommande(LignesCommande ligne) {
        String query = "INSERT INTO lignes_commande (commande_id, menu_id, menu_nom, quantite, prix_unitaire, prix_ligne) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = dbConnection.prepareStatement(query)) {
            ps.setInt(1, ligne.getCommande_id());
            ps.setInt(2, ligne.getMenu_id());
            ps.setString(3, ligne.getMenu_nom());
            ps.setInt(4, ligne.getQuantite());
            ps.setDouble(5, ligne.getPrix_unitaire());
            ps.setDouble(6, ligne.getPrix_ligne());

            int nbRowModified = ps.executeUpdate();
            return nbRowModified > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean updateLignesCommande(int id, LignesCommande ligne) {
        String query = "UPDATE lignes_commande SET commande_id=?, menu_id=?, menu_nom=?, quantite=?, prix_unitaire=?, prix_ligne=? WHERE id=?";

        try (PreparedStatement ps = dbConnection.prepareStatement(query)) {
            ps.setInt(1, ligne.getCommande_id());
            ps.setInt(2, ligne.getMenu_id());
            ps.setString(3, ligne.getMenu_nom());
            ps.setInt(4, ligne.getQuantite());
            ps.setDouble(5, ligne.getPrix_unitaire());
            ps.setDouble(6, ligne.getPrix_ligne());
            ps.setInt(7, id);

            int nbRowModified = ps.executeUpdate();
            return nbRowModified > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean deleteLignesCommande(int id) {
        String query = "DELETE FROM lignes_commande WHERE id=?";

        try (PreparedStatement ps = dbConnection.prepareStatement(query)) {
            ps.setInt(1, id);

            int nbRowModified = ps.executeUpdate();
            return nbRowModified > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
