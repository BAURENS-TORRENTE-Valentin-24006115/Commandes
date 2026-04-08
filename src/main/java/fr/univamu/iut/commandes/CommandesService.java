package fr.univamu.iut.commandes;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import java.util.ArrayList;


/**
 * Classe utilisée pour récupérer les informations nécessaires à la ressource
 * (permet de dissocier ressource et mode d'accès aux données)
 */
public class CommandesService {

    /**
     * Référentiel d'accès aux données des commandes
     */
    protected CommandesRepoInterface commandesRepo;

    /**
     * Constructeur permettant d'injecter l'accès aux données
     * @param commandesRepo objet implémentant l'interface d'accès aux données
     */
    public CommandesService(CommandesRepoInterface commandesRepo) {
        this.commandesRepo = commandesRepo;
    }

    /**
     * Récupère toutes les commandes et les retourne au format JSON
     * 
     * @return une chaîne JSON contenant toutes les commandes
     */
    public String getAllCommandessJSON() {
        ArrayList<Commandes> allCommandess = commandesRepo.getAllCommandes();

        String result = null;
        try (Jsonb jsonb = JsonbBuilder.create()) {
            result = jsonb.toJson(allCommandess);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        return result;
    }

    /**
     * Récupère une commande spécifique et la retourne au format JSON
     * 
     * @param id l'id de la commande à récupérer
     * @return une chaîne JSON contenant la commande, ou null si non trouvée
     */
    public String getCommandesJSON(int id) {
        String result = null;
        Commandes myCommandes = commandesRepo.getCommandes(id);

        if (myCommandes != null) {
            try (Jsonb jsonb = JsonbBuilder.create()) {
                result = jsonb.toJson(myCommandes);
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }
        return result;
    }

    /**
     * Crée une nouvelle commande
     * 
     * @param commande l'objet Commandes à créer
     * @return true si la création a réussi, false sinon
     */
    public boolean createCommandes(Commandes commande) {
        return commandesRepo.createCommandes(commande);
    }

    /**
     * Met à jour une commande existante
     * 
     * @param id l'id de la commande à mettre à jour
     * @param commande les nouvelles informations
     * @return true si la mise à jour a réussi, false sinon
     */
    public boolean updateCommandes(int id, Commandes commande) {
        return commandesRepo.updateCommandes(id, commande);
    }

    /**
     * Supprime une commande
     * 
     * @param id l'id de la commande à supprimer
     * @return true si la suppression a réussi, false sinon
     */
    public boolean deleteCommandes(int id) {
        return commandesRepo.deleteCommandes(id);
    }

    /**
     * Récupère les lignes d'une commande et les retourne au format JSON
     * 
     * @param commande_id l'id de la commande
     * @return une chaîne JSON contenant les lignes de la commande
     */
    public String getLignesCommandeJSON(int commande_id) {
        ArrayList<LignesCommande> lignes = commandesRepo.getLignesCommande(commande_id);

        String result = null;
        try (Jsonb jsonb = JsonbBuilder.create()) {
            result = jsonb.toJson(lignes);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        return result;
    }

    /**
     * Crée une nouvelle ligne de commande
     * 
     * @param ligne l'objet LignesCommande à créer
     * @return true si la création a réussi, false sinon
     */
    public boolean createLignesCommande(LignesCommande ligne) {
        return commandesRepo.createLignesCommande(ligne);
    }

    /**
     * Met à jour une ligne de commande existante
     * 
     * @param id l'id de la ligne à mettre à jour
     * @param ligne les nouvelles informations
     * @return true si la mise à jour a réussi, false sinon
     */
    public boolean updateLignesCommande(int id, LignesCommande ligne) {
        return commandesRepo.updateLignesCommande(id, ligne);
    }

    /**
     * Supprime une ligne de commande
     * 
     * @param id l'id de la ligne à supprimer
     * @return true si la suppression a réussi, false sinon
     */
    public boolean deleteLignesCommande(int id) {
        return commandesRepo.deleteLignesCommande(id);
    }
}
