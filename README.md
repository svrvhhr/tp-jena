[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/DflF3Vnq)
# Survol de la bibliothèque Jena
Compléter ce fichier README.md en répondant aux questions posées dans chaque section puis faire un `push` sur le dépôt github `origin`.

Étudiant: 22500508, HARROUCHE, Sarah 

## Choix et exploration du jeu de données
- **Choisir un jeu de données à manipuler**.
Vous trouverez sur [Kaggle](https://www.kaggle.com/datasets) ou [Datagouv](https://www.data.gouv.fr/datasets) plusieurs jeux de données dans divers formats.
Par exemple, le jeu de données [Board Games Dataset in CSV](https://www.kaggle.com/datasets/seanbcoates/board-games-dataset-in-csv/data?select=board_games.csv) est une extraction du site [BoardGameGeek](https://boardgamegeek.com/) concernant les jeux de société.
Directement au format RDF, vous pouvez récupérer des données sur le site de la [BNF](https://data.bnf.fr/).
- Quelles données sont décrites dans le fichier choisi ?
Les données respectent-elles un schéma particulier (ontologie) ?

>
> Le jeu de données choisi provient de la **Bibliothèque nationale de France (BNF)** via le site **data.bnf.fr**.
> Il décrit une œuvre (ex. *Les Misérables*) et des informations associées comme son titre, son créateur (auteur) et d’autres métadonnées bibliographiques.
>
> Les données sont manipulées au format RDF (dans ce TP, un extrait simplifié est fourni dans un fichier Turtle).
> Elles s’appuient sur des vocabulaires standards, par exemple **Dublin Core Terms** :
> `dcterms:title`, `dcterms:creator`, …
>
> Les données respectent donc un schéma RDF basé sur des vocabulaires existants (plutôt qu’une ontologie “maison”).
>

## L'API [RDF Core](https://jena.apache.org/documentation/rdf/) de Jena
La bibliothèque Jena offre plusieurs API pour manipuler des données RDF.

![Architecture de la bibliothèque Jena](https://jena.apache.org/images/jena-architecture.png "Architecture de la bibliothèque Jena (source https://jena.apache.org/getting_started/)")

- Quelles interfaces/classes de la bibliothèque [RDF Core](https://jena.apache.org/documentation/rdf/) de Jena permettent la manipulation d'un jeu de données RDF (graphe RDF, ressource, triplet, …) ?

### Interfaces et classes principales

> L’API RDF Core de Jena permet la manipulation de graphes RDF à travers les interfaces et classes suivantes :
> 
> - `Model` : représente un graphe RDF.
> - `ModelFactory` : permet de créer un modèle RDF.
> - `Resource` : représente une ressource RDF.
> - `Property` : représente une propriété RDF.
> - `Literal` : représente une valeur littérale.
> - `Statement` : représente un triplet RDF (sujet, prédicat, objet).
> - `StmtIterator` : permet de parcourir les triplets du modèle.
> 
---
- Quelles étapes permettent de créer « à la main » un jeu de données RDF ?


### Création d’un jeu de données RDF « à la main »

> Les étapes pour créer un jeu de données RDF sont :

> 1. Créer un modèle RDF avec `ModelFactory`.
> 2. Définir un namespace.
> 3. Créer des ressources (`Resource`).
> 4. Créer des propriétés (`Property`).
> 5. Ajouter des triplets au modèle avec la méthode `add()` ou `addProperty()`.

---
- Implémenter un test unitaire JUnit 5 illustrant ces étapes avec un exemple simple issu du jeu de données choisi.

>
> *Implémenter la méthode `anotherSimpleTest` de la classe `fr.uvsq.ws.jena.JenaSimpleTest`*
> La méthode `anotherSimpleTest` a été implémentée dans `fr.uvsq.ws.jena.JenaSimpleTest`.

## Les [I/O](https://jena.apache.org/documentation/io/) avec Jena
- Quelles étapes permettent de charger un jeu de données RDF à partir d'un fichier ?
### Chargement d’un jeu de données RDF

> Pour charger un jeu de données RDF à partir d’un fichier :

> 1. Créer un modèle vide.
> 2. Utiliser `RDFDataMgr.read()` ou `FileManager.get().readModel()`.
> 3. Retourner le modèle chargé.

> Implémenter la méthode `loadDataset` de la classe `fr.uvsq.ws.jena.App` pour charger tout ou partie du jeu de données choisi.
> Les méthodes `loadDataset`, `displayDataset` et `queryDataset` ont été implémentées dans `fr.uvsq.ws.jena.App`.

- Quelles méthodes permettent de [naviguer](https://jena.apache.org/tutorials/rdf_api.html#ch-Querying-a-Model) dans un jeu de données RDF ?
Parcourir le jeu de données et afficher quelques informations.

>
> Pour naviguer dans un jeu de données RDF avec Jena, on peut utiliser :
>
> - `model.listStatements()` : parcourir tous les triplets.
> - `model.listSubjects()` : lister les sujets.
> - `model.listObjects()` : lister les objets.
> - `model.getResource(uri)` : accéder à une ressource spécifique.
> - `StmtIterator` : itérateur permettant de parcourir les triplets.
>
> Dans ce TP, la méthode `displayDataset` utilise `listStatements()` afin d’afficher les triplets présents dans le modèle.
>


## Interrogation avec [SPARQL/ARC](https://jena.apache.org/documentation/query/)
- Comment utiliser le langage SPARQL avec la bibliothèque Jena ?
Quelles sont les principales [classes et méthodes](https://jena.apache.org/documentation/query/app_api.html) utilisées pour cela ?

> Pour exécuter des requêtes SPARQL avec Jena (ARQ), on utilise principalement :
> 
> - `Query` : représentation d’une requête SPARQL
> - `QueryFactory.create(String)` : création de la requête à partir d’un texte
> - `QueryExecution` : exécution de la requête
> - `QueryExecutionFactory.create(Query, Model)` : création de l’exécuteur
> - `ResultSet` : résultats d’une requête `SELECT`
> - `ResultSetFormatter` : affichage des résultats (console)


- Écrire et exécuter quelques requêtes SPARQL sur le jeu de données choisi

> 1. Écrire la requête SPARQL sous forme de chaîne.
> 2. Créer un objet `Query`.
> 3. Créer un `QueryExecution` sur le `Model`.
> 4. Exécuter (`execSelect`, `execAsk`, `execConstruct`, `execDescribe`) et afficher les résultats.

> Étapes : écrire la requête → `QueryFactory` → `QueryExecutionFactory` → `execSelect()` → affichage via `ResultSetFormatter`.

>
> Exemple de requête SPARQL utilisée dans ce TP :
>
> ```sparql
> PREFIX dcterms: <http://purl.org/dc/terms/>
>
> SELECT ?work ?title
> WHERE {
>   ?work dcterms:title ?title .
> }
> LIMIT 5
> ```
>
> Cette requête permet de récupérer les œuvres ainsi que leur titre à partir des données RDF.
> Elle est exécutée dans la méthode `queryDataset` de la classe `App`.
>

## Quelques fonctionnalités avancées de Jena
Étudier l'une des fonctionnalités suivantes et implémenter un exemple simple.

- Gestion des [ontologies OWL](https://jena.apache.org/documentation/ontology/)
- Support de l'[inférence](https://jena.apache.org/documentation/inference/#rule-based-reasoning)
- Contraintes [SHACL](https://jena.apache.org/documentation/shacl/) et [ShEx](https://jena.apache.org/documentation/shex/)
- Recherche en [texte intégral](https://jena.apache.org/documentation/query/text-query.html)

### Gestion d’ontologies OWL (OntModel)

> Jena fournit l’API Ontology permettant de manipuler des concepts OWL/RDFS via `OntModel`.
> Cela permet de définir des classes (`OntClass`), des propriétés (`ObjectProperty`) et des individus (`Individual`),
> puis d’explorer ou enrichir un graphe RDF avec une structure plus sémantique qu’un simple `Model`.


## Construction du projet
```bash
./mvnw package
```

## Références
- [Apache Jena](https://jena.apache.org/)
  - [Tutoriels](http://jena.apache.org/tutorials/index.html)
    - [Introduction au RDF et à l'API RDF de Jena](https://web-semantique.developpez.com/tutoriels/jena/introduction-rdf/)
    - [Le tutoriel SPARQL](https://web-semantique.developpez.com/tutoriels/jena/arq/introduction-sparql/)
    - [ARQ - API Application](https://web-semantique.developpez.com/tutoriels/jena/arq/api-application/)
    - [Comment utiliser les entrées/sorties RDF de Jena](https://web-semantique.developpez.com/tutoriels/jena/io/)
  - [Utilisation avec Maven](https://jena.apache.org/download/maven.html)
  - [Outils](https://jena.apache.org/documentation/tools/index.html) en ligne de commande

### Autres bibliothèques RDF
- [Redland RDF Libraries](https://librdf.org/) (C)
- [RDFLib](https://rdflib.readthedocs.io/en/stable/) (Python)
