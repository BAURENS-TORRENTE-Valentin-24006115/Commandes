package fr.univamu.iut.commandes;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour la classe LignesCommande
 */
class LignesCommandeTest {

    private LignesCommande ligne;

    @BeforeEach
    void setUp() {
        ligne = new LignesCommande(1, 1, 5, "Menu Pizza", 2, 12.50);
    }

    @Test
    void testConstructeurAvecParametres() {
        assertEquals(1, ligne.getId());
        assertEquals(1, ligne.getCommande_id());
        assertEquals(5, ligne.getMenu_id());
        assertEquals("Menu Pizza", ligne.getMenu_nom());
        assertEquals(2, ligne.getQuantite());
        assertEquals(12.50, ligne.getPrix_unitaire());
        assertEquals(25.00, ligne.getPrix_ligne());
    }

    @Test
    void testConstructorSansId() {
        LignesCommande ligneSansId = new LignesCommande(1, 5, "Menu Pizza", 2, 12.50);

        assertEquals(1, ligneSansId.getCommande_id());
        assertEquals(5, ligneSansId.getMenu_id());
        assertEquals("Menu Pizza", ligneSansId.getMenu_nom());
        assertEquals(2, ligneSansId.getQuantite());
        assertEquals(12.50, ligneSansId.getPrix_unitaire());
        assertEquals(25.00, ligneSansId.getPrix_ligne());
    }

    @Test
    void testRecalculerPrixLigneApresMofificationQuantite() {
        assertEquals(25.00, ligne.getPrix_ligne());

        ligne.setQuantite(3);
        assertEquals(37.50, ligne.getPrix_ligne());
    }

    @Test
    void testRecalculerPrixLigneApresMofificationPrixUnitaire() {
        assertEquals(25.00, ligne.getPrix_ligne());

        ligne.setPrix_unitaire(15.00);
        assertEquals(30.00, ligne.getPrix_ligne());
    }

    @Test
    void testRecalculerPrixLigneApresMofificationQuantiteEtPrix() {
        assertEquals(25.00, ligne.getPrix_ligne());

        ligne.setQuantite(3);
        ligne.setPrix_unitaire(15.00);
        assertEquals(45.00, ligne.getPrix_ligne());
    }

    @Test
    void testSetterGetter() {
        ligne.setId(10);
        ligne.setCommande_id(2);
        ligne.setMenu_id(7);
        ligne.setMenu_nom("Menu Pâtes");
        ligne.setQuantite(1);
        ligne.setPrix_unitaire(20.50);

        assertEquals(10, ligne.getId());
        assertEquals(2, ligne.getCommande_id());
        assertEquals(7, ligne.getMenu_id());
        assertEquals("Menu Pâtes", ligne.getMenu_nom());
        assertEquals(1, ligne.getQuantite());
        assertEquals(20.50, ligne.getPrix_unitaire());
    }

    @Test
    void testPrixLigneAvecQuantiteZero() {
        ligne.setQuantite(0);
        assertEquals(0.0, ligne.getPrix_ligne());
    }

    @Test
    void testPrixLigneAvecPrixUnitaireZero() {
        ligne.setPrix_unitaire(0.0);
        assertEquals(0.0, ligne.getPrix_ligne());
    }

    @Test
    void testConstructeurParDefaut() {
        LignesCommande ligneParDefaut = new LignesCommande();
        assertNotNull(ligneParDefaut);
    }
}

