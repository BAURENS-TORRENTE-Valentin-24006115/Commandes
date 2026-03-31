-- Script de création des tables pour le microservice de Commandes
-- Base de données MariaDB

-- Table des commandes
CREATE TABLE IF NOT EXISTS commandes (
    id                  INT             PRIMARY KEY,
    abonne_id           INT             NOT NULL,
    date_commande       TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    adresse_livraison   VARCHAR(255)    NOT NULL,
    date_livraison      DATE            NOT NULL,
    prix_total          DECIMAL(10, 2)  NOT NULL DEFAULT 0.00
);

-- Table des lignes de commande
CREATE TABLE IF NOT EXISTS lignes_commande (
    id              INT             PRIMARY KEY AUTO_INCREMENT,
    commande_id     INT             NOT NULL,
    menu_id         INT             NOT NULL,
    menu_nom        VARCHAR(100)    NOT NULL,
    quantite        INT             NOT NULL,
    prix_unitaire   DECIMAL(10, 2)  NOT NULL,
    prix_ligne      DECIMAL(10, 2)  NOT NULL,

    CONSTRAINT fk_lignes_commande
        FOREIGN KEY (commande_id)
        REFERENCES commandes(id)
        ON DELETE CASCADE
);

-- Créer un index sur commande_id pour optimiser les jointures
CREATE INDEX idx_lignes_commande_id ON lignes_commande(commande_id);

-- Créer un index sur abonne_id pour les recherches par abonné
CREATE INDEX idx_commandes_abonne_id ON commandes(abonne_id);

-- Données d'exemple pour test
-- INSERT INTO commandes (id, abonne_id, date_commande, adresse_livraison, date_livraison, prix_total)
-- VALUES (1, 10, '2026-03-31 10:00:00', '123 Rue de la Paix, Paris', '2026-04-02', 45.50);

-- INSERT INTO lignes_commande (commande_id, menu_id, menu_nom, quantite, prix_unitaire, prix_ligne)
-- VALUES (1, 5, 'Menu Pizza', 2, 12.50, 25.00);

-- INSERT INTO lignes_commande (commande_id, menu_id, menu_nom, quantite, prix_unitaire, prix_ligne)
-- VALUES (1, 7, 'Menu Pâtes', 1, 20.50, 20.50);

