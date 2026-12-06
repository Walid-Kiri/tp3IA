P 3 – Utilisation de ChatGPT
1. Appliquer l'exemple REST du cours au guide touristique

Problème rencontré
Je suis parti de l'exemple HelloResource du cours. Dans GuideTouristiqueResource, je devais récupérer le lieu dans l'URL, puis passer d'une réponse en texte à un tableau JSON contenant ce lieu.

Raison de l'utilisation de l'IA
J'avais vu les deux versions de la méthode séparément. Je voulais voir où placer les annotations et comment écrire la classe entière pour le test du tableau.

Prompt utilisé
« donne le code complet ». Dans cet échange, je parlais de GuideTouristiqueResource.java à l'étape du tableau JSON.

Réponse de l'IA
ChatGPT m'a donné la classe complète. Voici l'extrait de la méthode :

java
public String[] endroitsDeVisite(@PathParam("ville_ou_pays") String villeOuPays) {
return new String[] { villeOuPays };
}

Ce que j'ai appris
@PathParam récupère le texte de l'URL. Quand je renvoie ce texte dans un tableau à un élément, le navigateur affiche ["nice"].

2. Compléter le pom.xml pour utiliser Gemini

Problème rencontré
Mon POM ciblait Java 8. Il contenait déjà Jakarta EE et JUnit, et je devais ajouter les dépendances nécessaires pour appeler Gemini avec LangChain4j.

Raison de l'utilisation de l'IA
J'ai demandé à l'IA d'adapter mon pom.xml à celui du TP2 pour y ajouter les dépendances nécessaires. Je voulais reprendre les deux dépendances du TP2 dans mon projet REST et compiler en Java 25. Je lui ai donné les deux POM : celui de mon projet REST et celui du TP2.

Prompt utilisé
Après avoir collé mon pom.xml et celui du TP2 dans le message, j'ai écrit : « adapte ce pom xml pour ajouter les dependances necessaires ».

Réponse de l'IA
ChatGPT m'a donné le POM complet, adapté à partir de celui du TP2, avec maven.compiler.release réglé à 25.

Ce que j'ai appris
langchain4j me permet de créer le service IA avec AiServices. Le module langchain4j-google-genai fournit GoogleGenAiChatModel pour appeler Gemini. La version de Java se règle séparément dans les propriétés du POM.