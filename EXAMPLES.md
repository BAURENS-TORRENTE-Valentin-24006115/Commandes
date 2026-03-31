# Exemples d'utilisation de l'API Commandes

## Récupérer toutes les commandes

```bash
curl -X GET http://localhost:8080/Commandes/api/commands \
  -H "Content-Type: application/json"
```

Réponse:
```json
[
  {
    "id": 1,
    "abonne_id": 10,
    "adresse_livraison": "123 Rue de la Paix, Paris",
    "date_commande": "2026-03-31T10:00:00",
    "date_livraison": "2026-04-02",
    "prix_total": 45.50,
    "lignes": [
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
  }
]
```

## Récupérer une commande spécifique

```bash
curl -X GET http://localhost:8080/Commandes/api/commands/1 \
  -H "Content-Type: application/json"
```

## Créer une nouvelle commande

```bash
curl -X POST http://localhost:8080/Commandes/api/commands \ -H "Content-Type: application/json" \ -d '{"id": 2,"abonne_id": 15,"adresse_livraison":"456 Avenue des Champs","date_commande":"2026-03-31T14:30:00","date_livraison": "2026-04-03","prix_total": 0,"lignes": []}'
```

## Mettre à jour une commande

```bash
curl -X PUT http://localhost:8080/Commandes/api/commands/1 \
  -H "Content-Type: application/json" \
  -d '{
    "id": 1,
    "abonne_id": 10,
    "adresse_livraison": "789 Boulevard Saint-Germain",
    "date_commande": "2026-03-31T10:00:00",
    "date_livraison": "2026-04-05",
    "prix_total": 45.50,
    "lignes": []
  }'
```

## Supprimer une commande

```bash
curl -X DELETE http://localhost:8080/Commandes/api/commands/1 \
  -H "Content-Type: application/json"
```

## Récupérer les lignes d'une commande

```bash
curl -X GET http://localhost:8080/Commandes/api/commands/1/lignes \
  -H "Content-Type: application/json"
```

Réponse:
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
  },
  {
    "id": 2,
    "commande_id": 1,
    "menu_id": 7,
    "menu_nom": "Menu Pâtes",
    "quantite": 1,
    "prix_unitaire": 20.50,
    "prix_ligne": 20.50
  }
]
```

## Ajouter une ligne à une commande

```bash
curl -X POST http://localhost:8080/Commandes/api/commands/lignes \
  -H "Content-Type: application/json" \
  -d '{
    "commande_id": 1,
    "menu_id": 5,
    "menu_nom": "Menu Pizza",
    "quantite": 2,
    "prix_unitaire": 12.50
  }'
```

## Modifier une ligne de commande

```bash
curl -X PUT http://localhost:8080/Commandes/api/commands/lignes/1 \
  -H "Content-Type: application/json" \
  -d '{
    "id": 1,
    "commande_id": 1,
    "menu_id": 5,
    "menu_nom": "Menu Pizza",
    "quantite": 3,
    "prix_unitaire": 12.50,
    "prix_ligne": 37.50
  }'
```

## Supprimer une ligne de commande

```bash
curl -X DELETE http://localhost:8080/Commandes/api/commands/lignes/1 \
  -H "Content-Type: application/json"
```

## Notes importantes

1. **Calcul automatique du prix de la ligne**: 
   - Lorsqu'une ligne est créée ou modifiée, le `prix_ligne` est automatiquement calculé: `quantité × prix_unitaire`

2. **Calcul du prix total**:
   - Le `prix_total` de la commande se recalcule automatiquement à partir de la somme des `prix_ligne` des toutes les lignes

3. **Suppression en cascade**:
   - Lorsqu'une commande est supprimée, toutes ses lignes associées sont automatiquement supprimées (via la contrainte `ON DELETE CASCADE`)

4. **Format des dates**:
   - Format ISO 8601: `YYYY-MM-DDTHH:MM:SS` pour `date_commande`
   - Format ISO 8601: `YYYY-MM-DD` pour `date_livraison`

5. **Validation**:
   - L'`abonne_id` doit être fourni
   - L'adresse de livraison est obligatoire
   - Les quantités doivent être positives
   - Les prix doivent être positifs

