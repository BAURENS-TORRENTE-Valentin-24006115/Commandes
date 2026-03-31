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
     * Objet permettant d'accéder au dépôt où sont stockées les informations sur les commandes
     */
    protected CommandesInterface CommandesRepo;

    /**
     * Constructeur permettant d'injecter l'accès aux données
     * @param CommandesRepo objet implémentant l'interface d'accès aux données
     */
    public CommandesService(CommandesInterface CommandesRepo) {
        this.CommandesRepo = CommandesRepo;
    }

    /**
     * Méthode retournant les informations sur toutes les commandes au format JSON
     * @return une chaîne de caractère contenant les informations au format JSON
     */
    public String getAllCommandessJSON() {
        ArrayList<Commandes> allCommandess = CommandesRepo.getAllCommandess();

        String result = null;
        try (Jsonb jsonb = JsonbBuilder.create()) {
            result = jsonb.toJson(allCommandess);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        return result;
    }

    /**
     * Méthode retournant au format JSON les informations sur une commande recherchée
     * @param id l'id de la commande recherchée
     * @return une chaîne de caractère contenant les informations au format JSON
     */
    public String getCommandesJSON(int id) {
        String result = null;
        Commandes myCommandes = CommandesRepo.getCommandes(id);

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
     * Méthode permettant de créer une nouvelle commande
     * @param commande l'objet Commandes à créer
     * @return true si la commande a été créée avec succès
     */
    public boolean createCommandes(Commandes commande) {
        return CommandesRepo.createCommandes(commande);
    }

    /**
     * Méthode permettant de mettre à jour une commande
     * @param id l'id de la commande à mettre à jour
     * @param commande les nouvelles informations
     * @return true si la commande a été mise à jour
     */
    public boolean updateCommandes(int id, Commandes commande) {
        return CommandesRepo.updateCommandes(id, commande);
    }

    /**
     * Méthode permettant de supprimer une commande
     * @param id l'id de la commande à supprimer
     * @return true si la commande a été supprimée
     */
    public boolean deleteCommandes(int id) {
        return CommandesRepo.deleteCommandes(id);
    }

    /**
     * Méthode retournant les lignes de commande au format JSON
     * @param commande_id l'id de la commande
     * @return une chaîne de caractère contenant les informations au format JSON
     */
    public String getLignesCommandeJSON(int commande_id) {
        ArrayList<LignesCommande> lignes = CommandesRepo.getLignesCommande(commande_id);

        String result = null;
        try (Jsonb jsonb = JsonbBuilder.create()) {
            result = jsonb.toJson(lignes);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        return result;
    }

    /**
     * Méthode permettant de créer une ligne de commande
     * @param ligne l'objet LignesCommande à créer
     * @return true si la ligne a été créée
     */
    public boolean createLignesCommande(LignesCommande ligne) {
        return CommandesRepo.createLignesCommande(ligne);
    }

    /**
     * Méthode permettant de mettre à jour une ligne de commande
     * @param id l'id de la ligne à mettre à jour
     * @param ligne les nouvelles informations
     * @return true si la ligne a été mise à jour
     */
    public boolean updateLignesCommande(int id, LignesCommande ligne) {
        return CommandesRepo.updateLignesCommande(id, ligne);
    }

    /**
     * Méthode permettant de supprimer une ligne de commande
     * @param id l'id de la ligne à supprimer
     * @return true si la ligne a été supprimée
     */
    public boolean deleteLignesCommande(int id) {
        return CommandesRepo.deleteLignesCommande(id);
    }
}
