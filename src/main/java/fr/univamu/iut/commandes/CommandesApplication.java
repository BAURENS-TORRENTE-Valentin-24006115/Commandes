package fr.univamu.iut.commandes;

import jakarta.enterprise.inject.Disposes;
import jakarta.enterprise.inject.Produces;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

@ApplicationPath("/api")
public class CommandesApplication extends Application {
    
    @Produces
    private CommandesMariadb openDbConnection(){
        CommandesMariadb db = null;

        try{
            db = new CommandesMariadb("jdbc:mariadb://mysql-valentin-baurens-torrente.alwaysdata.net/valentin-baurens-torrente_commandes_db", "valentin-baurens-torrente_comman", "Commandes1234!");
        }
        catch (Exception e){
            System.err.println(e.getMessage());
        }
        return db;
    }

    private void closeDbConnection(@Disposes CommandesInterface bookRepo ) {
        bookRepo.close();
    }
}