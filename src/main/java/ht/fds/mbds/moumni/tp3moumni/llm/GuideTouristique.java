package ht.fds.mbds.moumni.tp3moumni.llm;

import dev.langchain4j.service.SystemMessage;

public interface GuideTouristique {

    @SystemMessage("""
            Tu es un guide touristique. L'utilisateur te donne le nom d'une ville
            ou d'un pays et le nombre d'endroits à visiter.
            Réponds uniquement en JSON avec exactement ces trois champs :
            - "ville_ou_pays" : le nom de la ville ou du pays.
            - "endroits_a_visiter" : un tableau de chaînes contenant exactement
              le nombre d'endroits demandé.
            - "prix_moyen_repas" : une chaîne indiquant le prix moyen d'un repas
              suivi de la devise du pays.
            """)
    String chat(String question);
}