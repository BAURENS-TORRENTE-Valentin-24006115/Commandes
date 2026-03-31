package fr.univamu.iut.commandes;

/**
 * Classe représentant une ligne de commande
 */
public class LignesCommande {

    protected int id;

    protected int commande_id;

    protected int menu_id;

    protected String menu_nom;

    protected int quantite;

    protected double prix_unitaire;

    protected double prix_ligne;

    /**
     * Constructeur par défaut
     */
    public LignesCommande() {
    }

    /**
     * Constructeur avec paramètres
     */
    public LignesCommande(int id, int commande_id, int menu_id, String menu_nom, int quantite, double prix_unitaire) {
        this.id = id;
        this.commande_id = commande_id;
        this.menu_id = menu_id;
        this.menu_nom = menu_nom;
        this.quantite = quantite;
        this.prix_unitaire = prix_unitaire;
        this.prix_ligne = quantite * prix_unitaire;
    }

    /**
     * Constructeur sans id (pour création de nouvelles lignes)
     */
    public LignesCommande(int commande_id, int menu_id, String menu_nom, int quantite, double prix_unitaire) {
        this.commande_id = commande_id;
        this.menu_id = menu_id;
        this.menu_nom = menu_nom;
        this.quantite = quantite;
        this.prix_unitaire = prix_unitaire;
        this.prix_ligne = quantite * prix_unitaire;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCommande_id() {
        return commande_id;
    }

    public void setCommande_id(int commande_id) {
        this.commande_id = commande_id;
    }

    public int getMenu_id() {
        return menu_id;
    }

    public void setMenu_id(int menu_id) {
        this.menu_id = menu_id;
    }

    public String getMenu_nom() {
        return menu_nom;
    }

    public void setMenu_nom(String menu_nom) {
        this.menu_nom = menu_nom;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
        recalculerPrixLigne();
    }

    public double getPrix_unitaire() {
        return prix_unitaire;
    }

    public void setPrix_unitaire(double prix_unitaire) {
        this.prix_unitaire = prix_unitaire;
        recalculerPrixLigne();
    }

    public double getPrix_ligne() {
        return prix_ligne;
    }

    public void setPrix_ligne(double prix_ligne) {
        this.prix_ligne = prix_ligne;
    }

    /**
     * Recalcule le prix de la ligne (quantité * prix unitaire)
     */
    private void recalculerPrixLigne() {
        this.prix_ligne = this.quantite * this.prix_unitaire;
    }
}

