package fr.univamu.iut.commandes;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Disposes;
import jakarta.enterprise.inject.Produces;

/**
 * Fabrique CDI pour produire des instances de CommandesInterface
 */
@ApplicationScoped
public class CommandesFactory {

    @Produces
    public CommandesInterface createCommandesInterface(){
        System.out.println("===== @Produces createCommandesInterface() called =====");
        CommandesInterface db = null;

        try{
            // Création de l'instance concrète pour accéder à MariaDB
            db = new CommandesMariadb(
                "jdbc:mariadb://mysql-valentin-baurens-torrente.alwaysdata.net/valentin-baurens-torrente_commandes_db", 
                "valentin-baurens-torrente_comman", 
                "Commandes1234!"
            );
            System.out.println("Successfully created CommandesMariadb instance");
        }
        catch (Exception e){
            System.err.println("ERROR in createCommandesInterface: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println("Returning db = " + db);
        return db;
    }

    public void closeCommandesInterface(@Disposes CommandesInterface commandesRepo ) {
        System.out.println("===== closeCommandesInterface() called =====");
        if (commandesRepo != null) {
            commandesRepo.close();
        }
    }
}

