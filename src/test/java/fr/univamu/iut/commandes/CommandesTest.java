package fr.univamu.iut.commandes;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour la classe Commandes
 */
class CommandesTest {

    private Commandes commande;

    @BeforeEach
    void setUp() {
        commande = new Commandes();
    }

    @Test
    void testConstructeurParDefaut() {
        assertNotNull(commande.getLignes());
        assertEquals(0, commande.getLignes().size());
        assertEquals(0.0, commande.getPrix_total());
    }

    @Test
    void testAjouterUneLigne() {
        LignesCommande ligne = new LignesCommande(1, 1, 5, "Menu Pizza", 2, 12.50);
        commande.addLigne(ligne);

        assertEquals(1, commande.getLignes().size());
        assertEquals(25.00, commande.getPrix_total());
    }

    @Test
    void testAjouterPlusieurLignes() {
        LignesCommande ligne1 = new LignesCommande(1, 1, 5, "Menu Pizza", 2, 12.50);
        LignesCommande ligne2 = new LignesCommande(1, 2, 7, "Menu Pâtes", 1, 20.50);

        commande.addLigne(ligne1);
        commande.addLigne(ligne2);

        assertEquals(2, commande.getLignes().size());
        assertEquals(45.50, commande.getPrix_total());
    }

    @Test
    void testSupprimerUneLigne() {
        LignesCommande ligne1 = new LignesCommande(1, 1, 5, "Menu Pizza", 2, 12.50);
        LignesCommande ligne2 = new LignesCommande(1, 2, 7, "Menu Pâtes", 1, 20.50);

        commande.addLigne(ligne1);
        commande.addLigne(ligne2);
        commande.removeLigne(ligne1);

        assertEquals(1, commande.getLignes().size());
        assertEquals(20.50, commande.getPrix_total());
    }

    @Test
    void testRecalculerPrixTotal() {
        LignesCommande ligne = new LignesCommande(1, 1, 5, "Menu Pizza", 2, 12.50);
        commande.addLigne(ligne);

        assertEquals(25.00, commande.getPrix_total());

        // Modifier la quantité
        ligne.setQuantite(3);
        // Mettre à jour les lignes pour recalculer
        commande.setLignes(commande.getLignes());

        assertEquals(37.50, commande.getPrix_total());
    }

    @Test
    void testSetterGetter() {
        commande.setId(1);
        commande.setAbonne_id(10);
        commande.setAdresse_livraison("123 Rue de la Paix");
        commande.setDate_commande("2026-03-31T10:00:00");
        commande.setDate_livraison("2026-04-02");

        assertEquals(1, commande.getId());
        assertEquals(10, commande.getAbonne_id());
        assertEquals("123 Rue de la Paix", commande.getAdresse_livraison());
        assertEquals("2026-03-31T10:00:00", commande.getDate_commande());
        assertEquals("2026-04-02", commande.getDate_livraison());
    }

    @Test
    void testPrixTotalAvecLignesNull() {
        commande.setLignes(null);
        assertEquals(0.0, commande.getPrix_total());
    }
}

