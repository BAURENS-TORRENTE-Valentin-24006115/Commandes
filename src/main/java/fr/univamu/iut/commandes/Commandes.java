package fr.univamu.iut.commandes;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant une commande
 */
public class Commandes {

    protected int id;

    protected int abonne_id;

    protected String adresse_livraison;

    protected List<LignesCommande> lignes;

    protected String date_commande;

    protected String date_livraison;

    protected double prix_total;

    /**
     * Constructeur par défaut
     */
    public Commandes(){
        this.lignes = new ArrayList<>();
        this.prix_total = 0.0;
    }

    public Commandes(int id, int abonne_id, String adresse_livraison, List<LignesCommande> lignes, String date_commande, String date_livraison){
        this.id = id;
        this.abonne_id = abonne_id;
        this.adresse_livraison = adresse_livraison;
        this.lignes = (lignes == null) ? new ArrayList<>() : new ArrayList<>(lignes);
        this.date_commande = date_commande;
        this.date_livraison = date_livraison;
        recalculerPrixTotal();
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAbonne_id() {
        return abonne_id;
    }

    public void setAbonne_id(int abonne_id) {
        this.abonne_id = abonne_id;
    }

    public String getAdresse_livraison() {
        return adresse_livraison;
    }

    public void setAdresse_livraison(String adresse_livraison) {
        this.adresse_livraison = adresse_livraison;
    }

    public List<LignesCommande> getLignes() {
        return lignes;
    }

    public void setLignes(List<LignesCommande> lignes) {
        this.lignes = (lignes == null) ? new ArrayList<>() : new ArrayList<>(lignes);
        recalculerPrixTotal();
    }

    public String getDate_commande() {
        return date_commande;
    }

    public void setDate_commande(String date_commande) {
        this.date_commande = date_commande;
    }

    public String getDate_livraison() {
        return date_livraison;
    }

    public void setDate_livraison(String date_livraison) {
        this.date_livraison = date_livraison;
    }

    public double getPrix_total() {
        return prix_total;
    }

    public void setPrix_total(double prix_total) {
        this.prix_total = prix_total;
    }

    public void addLigne(LignesCommande ligne) {
        if (ligne != null) {
            this.lignes.add(ligne);
            recalculerPrixTotal();
        }
    }

    public void removeLigne(LignesCommande ligne) {
        if (ligne != null) {
            this.lignes.remove(ligne);
            recalculerPrixTotal();
        }
    }

    private void recalculerPrixTotal() {
        double total = 0.0;
        for (LignesCommande ligne : lignes) {
            if (ligne != null) {
                total += ligne.getPrix_ligne();
            }
        }
        this.prix_total = total;
    }
}