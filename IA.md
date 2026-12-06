TP 3 – Utilisation de ChatGPT
J’ai utilisé ChatGPT pour générer des extraits de code Java, notamment pour la méthode endroitsDeVisite de mon application REST.

Problème rencontré
Je devais récupérer le nom de la ville dans l’URL et le renvoyer dans un tableau JSON.

Raison de l’utilisation de l’IA
Je voulais un exemple de méthode JAX-RS qui fasse ces deux opérations.

Prompt utilisé
Après avoir donné la consigne et discuté de la classe GuideTouristiqueResource, j’ai écrit : « donne le code complet  ».

Réponse de l’IA
Extrait de la méthode proposée :
public String[] endroitsDeVisite(@PathParam("ville_ou_pays") String villeOuPays) {
return new String[] { villeOuPays };
}
Ce que vous avez appris
J’ai compris que @PathParam récupère le nom dans l’URL. Quand je renvoie ce nom dans un tableau Java avec @Produces("application/json"), le navigateur affiche par exemple ["nice"].
Pour le reste j'ai suivi le pdf du tp.