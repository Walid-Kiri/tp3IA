package ht.fds.mbds.moumni.tp3moumni.resource;

import ht.fds.mbds.moumni.tp3moumni.llm.LlmClient;
import jakarta.inject.Inject;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;

@Path("/guide")
public class GuideTouristiqueResource {

    @Inject
    private LlmClient llmClient;

    /**
     * Renvoie les endroits à visiter dans une ville ou un pays
     * ainsi que le prix moyen d'un repas dans la devise du pays.
     *
     * @param villeOuPays nom de la ville ou du pays demandé
     * @param nb nombre d'endroits à visiter, 2 par défaut
     * @return informations touristiques au format JSON
     */
    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces("application/json")
    public String endroitsDeVisite(
            @PathParam("ville_ou_pays") String villeOuPays,
            @QueryParam("nb") @DefaultValue("2") int nb) {

        String question = "Lieu : " + villeOuPays
                + "\nNombre d'endroits à visiter : " + nb;

        return llmClient.chat(question);
    }
}