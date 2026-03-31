# Microservice de Gestion des Commandes

Ce projet implémente un microservice REST pour la gestion des commandes et de leurs lignes associées.

## Architecture

### Structure de la base de données

#### Table `commandes`
```sql
CREATE TABLE commandes (
    id                  INT             PRIMARY KEY,
    abonne_id           INT             NOT NULL,
    date_commande       TIMESTAMP       NOT NULL,
    adresse_livraison   VARCHAR(255)    NOT NULL,
    date_livraison      DATE            NOT NULL,
    prix_total          DECIMAL(10, 2)  NOT NULL
);
```

#### Table `lignes_commande`
```sql
CREATE TABLE lignes_commande (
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
```

## Classe métier

### Commandes
Représente une commande complète avec ses informations et ses lignes.

**Attributs:**
- `id`: Identifiant unique de la commande
- `abonne_id`: ID de l'abonné/client qui fait la commande
- `adresse_livraison`: Adresse de livraison
- `lignes`: Liste des lignes de commande (LignesCommande)
- `date_commande`: Date de création de la commande
- `date_livraison`: Date prévue de livraison
- `prix_total`: Montant total de la commande (recalculé automatiquement)

**Méthodes principales:**
- `addLigne(LignesCommande)`: Ajoute une ligne et recalcule le prix total
- `removeLigne(LignesCommande)`: Supprime une ligne et recalcule le prix total
- `recalculerPrixTotal()`: Recalcule le prix total à partir des lignes

### LignesCommande
Représente une ligne de détail dans une commande.

**Attributs:**
- `id`: Identifiant unique de la ligne
- `commande_id`: ID de la commande associée
- `menu_id`: ID du menu commandé
- `menu_nom`: Nom du menu
- `quantite`: Quantité commandée
- `prix_unitaire`: Prix unitaire du menu
- `prix_ligne`: Prix total de la ligne (quantite × prix_unitaire)

**Méthodes principales:**
- `setQuantite()`: Change la quantité et recalcule le prix de la ligne
- `setPrix_unitaire()`: Change le prix unitaire et recalcule le prix de la ligne

## API REST

### Base path: `/api/commands`

#### Endpoints Commandes

##### GET /api/commands
Récupère toutes les commandes avec leurs lignes.

**Réponse (200):**
```json
[
  {
    "id": 1,
    "abonne_id": 10,
    "adresse_livraison": "123 Rue de la Paix",
    "lignes": [...],
    "date_commande": "2026-03-31T10:00:00",
    "date_livraison": "2026-04-02",
    "prix_total": 45.50
  }
]
```

##### GET /api/commands/{id}
Récupère une commande spécifique par son ID.

**Paramètres:**
- `id` (path): Identifiant de la commande

**Réponse (200):**
```json
{
  "id": 1,
  "abonne_id": 10,
  "adresse_livraison": "123 Rue de la Paix",
  "lignes": [...],
  "date_commande": "2026-03-31T10:00:00",
  "date_livraison": "2026-04-02",
  "prix_total": 45.50
}
```

**Erreur (404):** Commande non trouvée

##### POST /api/commands
Crée une nouvelle commande.

**Corps (JSON):**
```json
{
  "id": 1,
  "abonne_id": 10,
  "adresse_livraison": "123 Rue de la Paix",
  "date_commande": "2026-03-31T10:00:00",
  "date_livraison": "2026-04-02",
  "prix_total": 45.50,
  "lignes": []
}
```

**Réponse (201):** "created"

##### PUT /api/commands/{id}
Met à jour une commande existante.

**Paramètres:**
- `id` (path): Identifiant de la commande

**Corps (JSON):** Objet Commandes avec les nouvelles informations

**Réponse (200):** "updated"

**Erreur (404):** Commande non trouvée

##### DELETE /api/commands/{id}
Supprime une commande (et ses lignes en cascade).

**Paramètres:**
- `id` (path): Identifiant de la commande à supprimer

**Réponse (200):** "deleted"

**Erreur (404):** Commande non trouvée

#### Endpoints Lignes de Commande

##### GET /api/commands/{commande_id}/lignes
Récupère toutes les lignes d'une commande.

**Paramètres:**
- `commande_id` (path): Identifiant de la commande

**Réponse (200):**
```json
[
  {
    "id": 1,
    "commande_id": 1,
    "menu_id": 5,
    "menu_nom": "Menu Pizza",
    "quantite": 2,
    "prix_unitaire": 12.50,
    "prix_ligne": 25.00
  }
]
```

##### POST /api/commands/lignes
Crée une nouvelle ligne de commande.

**Corps (JSON):**
```json
{
  "commande_id": 1,
  "menu_id": 5,
  "menu_nom": "Menu Pizza",
  "quantite": 2,
  "prix_unitaire": 12.50
}
```

**Réponse (201):** "created"

##### PUT /api/commands/lignes/{id}
Met à jour une ligne de commande.

**Paramètres:**
- `id` (path): Identifiant de la ligne

**Corps (JSON):** Objet LignesCommande avec les nouvelles informations

**Réponse (200):** "updated"

**Erreur (404):** Ligne non trouvée

##### DELETE /api/commands/lignes/{id}
Supprime une ligne de commande.

**Paramètres:**
- `id` (path): Identifiant de la ligne à supprimer

**Réponse (200):** "deleted"

**Erreur (404):** Ligne non trouvée

## Architecture du projet

### Couches

1. **Ressource (REST)** - `CommandesResource.java`
   - Expose les endpoints REST
   - Gère les requêtes HTTP

2. **Service** - `CommandesService.java`
   - Logique métier
   - Conversion JSON/objets

3. **Interface d'accès** - `CommandesInterface.java`
   - Définit les contrats d'accès aux données

4. **Implémentation BD** - `CommandesMariadb.java`
   - Implémentation concrète avec MariaDB
   - Requêtes SQL préparées

5. **Modèles** - `Commandes.java`, `LignesCommande.java`
   - Objets métier
   - Logique de calcul (prix, etc.)

## Configuration

Modifier la classe `CommandesApplication.java` pour configurer:
- URL de la base de données MariaDB
- Identifiant utilisateur
- Mot de passe

```java
db = new CommandesMariadb(
    "jdbc:mariadb://mysql-[compte].alwaysdata.net/[compte]_commandes_db",
    "utilisateur",
    "motdepasse"
);
```

