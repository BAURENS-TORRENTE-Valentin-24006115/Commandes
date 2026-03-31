package fr.univamu.iut.commandes;

/**
 * Classe représentant un menu (utilisée à titre de référence)
 * Note: Les données du menu sont maintenant gérées via LignesCommande
 */
public class Menu {
    protected int menuId;
    protected String menuNom;
    protected int quantite;
    protected float prixUnitaire;
    protected float prixLigne;

    /**
     * Constructeur avec tous les paramètres
     */
    public Menu(int menuId, String menuNom, int quantite, float prixUnitaire) {
        this.menuId = menuId;
        this.menuNom = menuNom;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
        this.prixLigne = quantite * prixUnitaire;
    }

    /**
     * Constructeur par défaut
     */
    public Menu() {
    }

    // Getters et Setters
    public int getMenuId() {
        return menuId;
    }

    public void setMenuId(int menuId) {
        this.menuId = menuId;
    }

    public String getMenuNom() {
        return menuNom;
    }

    public void setMenuNom(String menuNom) {
        this.menuNom = menuNom;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
        recalculerPrixLigne();
    }

    public float getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(float prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
        recalculerPrixLigne();
    }

    public float getPrixLigne() {
        return prixLigne;
    }

    public void setPrixLigne(float prixLigne) {
        this.prixLigne = prixLigne;
    }

    /**
     * Recalcule le prix de la ligne
     */
    private void recalculerPrixLigne() {
        this.prixLigne = this.quantite * this.prixUnitaire;
    }
}
