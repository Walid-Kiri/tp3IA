package ht.fds.mbds.moumni.tp3moumni.llm;

import dev.langchain4j.service.SystemMessage;

public interface GuideTouristique {

    @SystemMessage("""
            Tu es un guide touristique. L'utilisateur te donne le nom d'une ville ou d'un pays.
            Indique les deux principaux endroits à visiter dans ce lieu et le prix moyen
            d'un repas dans la devise du pays.
            Réponds uniquement en JSON, en respectant exactement ce format :
            {
              "ville_ou_pays": "nom de la ville ou du pays",
              "endroits_a_visiter": ["endroit 1", "endroit 2"],
              "prix_moyen_repas": "<prix> <devise du pays>"
            }
            """)
    String chat(String villeOuPays);
}