package fr.univamu.iut.commandes;

import java.util.ArrayList;

public interface CommandesInterface {
    /**
     *  Méthode fermant le dépôt où sont stockées les informations sur les commandes
     */
    public void close();

    /**
     * Méthode retournant la commande dont l'id est passé en paramètre
     * @param id identifiant de la commande recherchée
     * @return un objet Commandes représentant la commande recherchée
     */
    public Commandes getCommandes(int id);

    /**
     * Méthode retournant la liste de toutes les commandes
     * @return une liste d'objets Commandes
     */
    public ArrayList<Commandes> getAllCommandess();

    /**
     * Méthode permettant de créer une nouvelle commande
     * @param commande l'objet Commandes à insérer
     * @return true si la commande a été créée avec succès
     */
    public boolean createCommandes(Commandes commande);

    /**
     * Méthode permettant de mettre à jour une commande
     * @param id identifiant de la commande à mettre à jour
     * @param commande les nouvelles informations de la commande
     * @return true si la commande a été mise à jour avec succès
     */
    public boolean updateCommandes(int id, Commandes commande);

    /**
     * Méthode permettant de supprimer une commande
     * @param id identifiant de la commande à supprimer
     * @return true si la commande a été supprimée avec succès
     */
    public boolean deleteCommandes(int id);

    /**
     * Méthode retournant les lignes de commande pour une commande donnée
     * @param commande_id identifiant de la commande
     * @return une liste d'objets LignesCommande
     */
    public ArrayList<LignesCommande> getLignesCommande(int commande_id);

    /**
     * Méthode permettant de créer une ligne de commande
     * @param ligne l'objet LignesCommande à insérer
     * @return true si la ligne a été créée avec succès
     */
    public boolean createLignesCommande(LignesCommande ligne);

    /**
     * Méthode permettant de mettre à jour une ligne de commande
     * @param id identifiant de la ligne à mettre à jour
     * @param ligne les nouvelles informations de la ligne
     * @return true si la ligne a été mise à jour avec succès
     */
    public boolean updateLignesCommande(int id, LignesCommande ligne);

    /**
     * Méthode permettant de supprimer une ligne de commande
     * @param id identifiant de la ligne à supprimer
     * @return true si la ligne a été supprimée avec succès
     */
    public boolean deleteLignesCommande(int id);
}
