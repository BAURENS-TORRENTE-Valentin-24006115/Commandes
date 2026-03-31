package fr.univamu.iut.commandes;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;


/**
 * Ressource associée aux commandes
 * (point d'accès de l'API REST)
 */
@Path("/commands")
@ApplicationScoped
public class CommandesResource {

    /**
     * Service utilisé pour accéder aux données des commandes et récupérer/modifier leurs informations
     */
    @Inject
    private CommandesInterface commandesRepo;

    private CommandesService service;

    /**
     * Constructeur par défaut
     */
    public CommandesResource() {
    }

    /**
     * Initialiser le service après l'injection des dépendances
     */
    @PostConstruct
    public void init() {
        System.out.println("===== init() called =====");
        System.out.println("commandesRepo = " + commandesRepo);
        if (commandesRepo != null) {
            this.service = new CommandesService(commandesRepo);
            System.out.println("Service initialized successfully with injected commandesRepo");
        } else {
            System.out.println("ERROR: commandesRepo is null! Service will not be properly initialized.");
            System.out.println("This likely means the @Produces method in CommandesFactory failed to create the CommandesInterface instance.");
            // Ne pas initialiser le service pour que les erreurs soient claires
            this.service = null;
        }
    }

    /**
     * Endpoint permettant de récupérer toutes les commandes enregistrées
     * @return la liste des commandes (avec leurs informations) au format JSON
     */
    @GET
    @Produces("application/json")
    public String getAllCommandes() {
        if (service == null) {
            System.out.println("ERROR: Service is null in getAllCommandes()");
            return "{\"error\":\"CommandesInterface was not properly injected. Check database connection.\"}";
        }
        return service.getAllCommandessJSON();
    }

    /**
     * Endpoint permettant de récupérer les informations d'une commande dont l'id est passé en paramètre
     * @param id id de la commande recherchée
     * @return les informations de la commande recherchée au format JSON
     */
    @GET
    @Path("{id}")
    @Produces("application/json")
    public String getCommandes(@PathParam("id") int id) {
        String result = service.getCommandesJSON(id);

        // si la commande n'a pas été trouvée
        if (result == null)
            throw new NotFoundException();

        return result;
    }

    /**
     * Endpoint permettant de créer une nouvelle commande
     * @param commande la commande transmise en HTTP au format JSON et convertie en objet Commandes
     * @return une réponse "created" avec l'id de la commande
     */
    @POST
    @Consumes("application/json")
    public Response createCommandes(Commandes commande) {
        if (service.createCommandes(commande)) {
            return Response.status(Response.Status.CREATED).entity("created").build();
        } else {
            return Response.status(Response.Status.BAD_REQUEST).entity("error").build();
        }
    }

    /**
     * Endpoint permettant de mettre à jour une commande
     * @param id l'id de la commande à mettre à jour
     * @param commande la commande transmise en HTTP au format JSON et convertie en objet Commandes
     * @return une réponse "updated" si la mise à jour a été effectuée, une erreur NotFound sinon
     */
    @PUT
    @Path("{id}")
    @Consumes("application/json")
    public Response updateCommandes(@PathParam("id") int id, Commandes commande) {
        if (!service.updateCommandes(id, commande))
            throw new NotFoundException();
        else
            return Response.ok("updated").build();
    }

    /**
     * Endpoint permettant de supprimer une commande
     * @param id l'id de la commande à supprimer
     * @return une réponse "deleted" si la suppression a été effectuée, une erreur NotFound sinon
     */
    @DELETE
    @Path("{id}")
    public Response deleteCommandes(@PathParam("id") int id) {
        if (!service.deleteCommandes(id))
            throw new NotFoundException();
        else
            return Response.ok("deleted").build();
    }

    /**
     * Endpoint permettant de récupérer les lignes de commande d'une commande
     * @param commande_id l'id de la commande
     * @return la liste des lignes de commande au format JSON
     */
    @GET
    @Path("{commande_id}/lignes")
    @Produces("application/json")
    public String getLignesCommande(@PathParam("commande_id") int commande_id) {
        return service.getLignesCommandeJSON(commande_id);
    }

    /**
     * Endpoint permettant de créer une ligne de commande
     * @param ligne la ligne de commande transmise en HTTP au format JSON
     * @return une réponse "created" si la création a été effectuée
     */
    @POST
    @Path("lignes")
    @Consumes("application/json")
    public Response createLignesCommande(LignesCommande ligne) {
        if (service.createLignesCommande(ligne)) {
            return Response.status(Response.Status.CREATED).entity("created").build();
        } else {
            return Response.status(Response.Status.BAD_REQUEST).entity("error").build();
        }
    }

    /**
     * Endpoint permettant de mettre à jour une ligne de commande
     * @param id l'id de la ligne à mettre à jour
     * @param ligne la ligne transmise en HTTP au format JSON
     * @return une réponse "updated" si la mise à jour a été effectuée
     */
    @PUT
    @Path("lignes/{id}")
    @Consumes("application/json")
    public Response updateLignesCommande(@PathParam("id") int id, LignesCommande ligne) {
        if (!service.updateLignesCommande(id, ligne))
            throw new NotFoundException();
        else
            return Response.ok("updated").build();
    }

    /**
     * Endpoint permettant de supprimer une ligne de commande
     * @param id l'id de la ligne à supprimer
     * @return une réponse "deleted" si la suppression a été effectuée
     */
    @DELETE
    @Path("lignes/{id}")
    public Response deleteLignesCommande(@PathParam("id") int id) {
        if (!service.deleteLignesCommande(id))
            throw new NotFoundException();
        else
            return Response.ok("deleted").build();
    }
}