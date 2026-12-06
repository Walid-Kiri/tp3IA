package ht.fds.mbds.moumni.tp3moumni.resource;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/guide")
public class GuideTouristiqueResource {

    /**
     * Retourne un tableau contenant le nom de la ville ou du pays indiqué dans l'URL.
     *
     * @param villeOuPays nom de la ville ou du pays à visiter
     * @return tableau dont l'unique élément est le lieu demandé
     */
    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces(MediaType.APPLICATION_JSON)
    public String[] endroitsDeVisite(@PathParam("ville_ou_pays") String villeOuPays) {
        return new String[] { villeOuPays };
    }
}