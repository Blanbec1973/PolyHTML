# Plan d'action PolyHTML

## Objectif

Terminer la prise en charge fonctionnelle du catalogue d'arrangements, vérifier le socle par des tests automatisés, puis maintenir le projet sur Java 25. La migration vers Spring Boot reste hors périmètre pour le moment.

## État actuel

- **Reconnaissance des fichiers d'arrangement — réalisée :** les fichiers préfixés `Cours Axx - ` sont chargés dans le catalogue comme domaine `ARRANGEMENT`, avec `xx` comme numéro. Les autres cours restent reconnus.
- **Reconnaissance et navigation CONTREPOINT — réalisée :** les fichiers `Cours Cxx - ` sont chargés comme domaine `CONTREPOINT`, indexés comme les arrangements, affichés depuis l'accueil et listés dans `CONTREPOINT.html`. Les titres provisoires des cours 41–55 sont dans `ContrepointConstants`.
- **Java 25 — configuration et validation réalisées :** le `pom.xml` cible actuellement les sources et le bytecode Java 25 ; les tests et une génération représentative passent sous le JDK 25 installé.
- **Exploitation des arrangements — réalisée :** la page d'accueil et `ARRANGEMENT.html` donnent accès aux cours d'arrangement du catalogue.
- **Couverture de tests — base en place :** des tests existent pour le catalogue, ses éléments, le parseur, les constructeurs de pages, le contexte de stratégie, l'écriture HTML et la génération complète du site. Les tests passent sous Java 25 ; les tests de navigation des arrangements devront être étoffés lorsque leurs règles métier seront confirmées.

## Étape 1 — Exploiter fonctionnellement le catalogue des arrangements

### Décisions et travail à faire

1. Confirmer que les nouveaux fichiers renommés utilisent uniformément la forme `Cours Cxx - ...`, avec `xx` sur un ou deux chiffres.
2. Vérifier la génération sur le dossier complet de cours, notamment la coexistence des domaines CONTREPOINT et ARRANGEMENT quand ils partagent un numéro.
3. Remplacer progressivement les titres provisoires dans `ContrepointConstants` par les titres confirmés des cours 41–55.

### Critères de fin

- Chaque arrangement et cours de contrepoint chargé est accessible depuis son index de domaine.
- Les noms de page de cours restent distincts entre domaines.
- Les tests de génération couvrent les préfixes `Cours Axx` et `Cours Cxx`.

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
| `CatalogFactory` | Fichiers de cours historiques, préfixes `Cours Axx` et `Cours Cxx`, fichiers ignorés, sous-dossiers et numéros spéciaux invalides. |
| `Control`, `View`, constructeurs de pages et stratégies | Tests directs des constructeurs et de `View`, plus génération de bout en bout : nettoyage de sortie, accueil, pages de domaines, pages de cours, arrangement et contrepoint. |
| `BuildPageContext` et `BuildPageStrategy` | Délégation à la stratégie sélectionnée. |
| `DocumentHTML` | Assemblage et écriture d'un document HTML. |
| `UtilsHtml` | Construction de l'élément d'intégration PDF avec les dimensions demandées. |

Après l'étape 1, étendre les tests de génération pour vérifier explicitement les nouvelles règles de navigation et de présentation des arrangements. Le test d'intégration courant vérifie le comportement existant ; il ne signifie pas que la navigation dédiée aux arrangements est déjà terminée.
