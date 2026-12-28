# Plan d'action PolyHTML

## Objectif

Terminer la prise en charge fonctionnelle du catalogue d'arrangements, vérifier le socle par des tests automatisés, puis maintenir le projet sur Java 25. La migration vers Spring Boot reste hors périmètre pour le moment.

## État actuel

- **Reconnaissance des fichiers d'arrangement — réalisée :** les fichiers préfixés `Cours Axx - ` sont chargés dans le catalogue comme domaine `ARRANGEMENT`, avec `xx` comme numéro. Les autres cours restent reconnus.
- **Java 25 — configuration et validation réalisées :** le `pom.xml` cible actuellement les sources et le bytecode Java 25 ; les tests et une génération représentative passent sous le JDK 25 installé.
- **Exploitation des arrangements — à réaliser :** le `View` génère seulement les pages de domaines `HARMONIE` et `MELODIE`. Le constructeur de pages de cours peut produire une page `ARRANGEMENT<numéro>.html`, mais il n'existe pas encore de navigation dédiée aux arrangements. Les règles d'affichage des fichiers d'arrangement restent à confirmer.
- **Couverture de tests — base en place :** des tests existent pour le catalogue, ses éléments, le parseur, les constructeurs de pages, le contexte de stratégie, l'écriture HTML et la génération complète du site. Les tests passent sous Java 25 ; les tests de navigation des arrangements devront être étoffés lorsque leurs règles métier seront confirmées.

## Étape 1 — Exploiter fonctionnellement le catalogue des arrangements

### Décisions et travail à faire

1. Confirmer le rôle des numéros `Axx` et des numéros de fichiers qui suivent le préfixe, ainsi que les documents qui doivent apparaître pour chaque arrangement.
2. Définir où et comment les arrangements sont accessibles depuis le site : page de navigation dédiée, liens depuis une page existante, ou autre organisation attendue.
3. Adapter `View` et les constructeurs de pages pour produire cette navigation et présenter les documents chargés dans le catalogue. Le comportement des cours mélodie et harmonie doit rester inchangé.
4. S'assurer que le tri et le regroupement ne confondent pas des arrangements distincts avec des cours mélodie/harmonie qui portent le même numéro.
5. Ajouter des tests de génération pour plusieurs arrangements, les fichiers associés à un arrangement, et les interactions avec les cours existants.
6. Mettre à jour `Documentation.md` lorsque les règles fonctionnelles sont confirmées.

### Critères de fin

- Chaque arrangement chargé dans le catalogue est accessible depuis le site produit.
- Les fichiers associés sont affichés conformément aux règles de métier confirmées.
- Plusieurs arrangements et cours mélodie/harmonie peuvent coexister sans collision de nom ou de tri.
- Les tests de génération confirment le résultat et les pages des cours existants restent inchangées.

## Étape 2 — Terminer la migration et valider Java 25

La configuration Maven cible Java 25 (`maven.compiler.source` et `maven.compiler.target`) et la suite de tests incluant une génération représentative a été exécutée avec succès sous JDK 25. Il reste à :

1. Vérifier la configuration IntelliJ et l'éventuelle intégration continue pour qu'elles utilisent le JDK 25.
2. Si la compilation doit contrôler une API Java précise, envisager de remplacer `source`/`target` par `maven.compiler.release` configuré à 25.
3. Conserver la génération représentative dans la suite automatisée et la compléter après la définition du comportement fonctionnel des arrangements.

### Critères de fin

- Les tests et la génération représentative passent sous JDK 25.
- Le JDK requis est explicite et documenté ; Maven ne compile pas par inadvertance avec une version antérieure.

## Étape 3 — Maintenir la couverture de tests

Les tests doivent couvrir les comportements publics de toutes les classes de production. La couverture actuelle se répartit ainsi :

| Zone de code | Tests |
|---|---|
| `Catalog`, `CatalogElement`, `Domain` | Ajout, accès, tri, calcul des index, égalité, copie et utilisation des domaines. |
| `CatalogFactory` | Fichiers de cours historiques, préfixes `Cours A1` et `Cours A12`, fichiers ignorés, sous-dossiers et numéro d'arrangement invalide. |
| `Control`, `View`, constructeurs de pages et stratégies | Tests directs des constructeurs et de `View`, plus génération de bout en bout : nettoyage de sortie, accueil, pages de domaines, pages de cours et page d'arrangement actuellement produite. |
| `BuildPageContext` et `BuildPageStrategy` | Délégation à la stratégie sélectionnée. |
| `DocumentHTML` | Assemblage et écriture d'un document HTML. |
| `UtilsHtml` | Construction de l'élément d'intégration PDF avec les dimensions demandées. |

Après l'étape 1, étendre les tests de génération pour vérifier explicitement les nouvelles règles de navigation et de présentation des arrangements. Le test d'intégration courant vérifie le comportement existant ; il ne signifie pas que la navigation dédiée aux arrangements est déjà terminée.
