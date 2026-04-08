package fr.univamu.iut.commandes;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

import java.util.HashSet;
import java.util.Set;

@ApplicationPath("/api")
public class CommandesApplication extends Application {

    @Override
    public Set<Object> getSingletons() {
        Set<Object> set = new HashSet<>();

        // Création de la connection à la base de données et initialisation du service associé
        CommandesService service = null;
        try {
            CommandesRepoMariadb db = new CommandesRepoMariadb("jdbc:mariadb://mysql-valentin-baurens-torrente.alwaysdata.net/valentin-baurens-torrente_commandes", "valentin-baurens-torrente_comman", "Commandes1234!");
            service = new CommandesService(db);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        // Création de la ressource en lui passant paramètre les services à exécuter en fonction
        // des différents endpoints proposés (i.e. requêtes HTTP acceptées)
        set.add(new CommandesResource(service));

        return set;

        }

    }

