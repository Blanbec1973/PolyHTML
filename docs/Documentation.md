# Documentation de PolyHTML

## À quoi sert le projet ?

PolyHTML est un petit générateur de site statique pour un répertoire de documents de polyphonies. Il parcourt un dossier local contenant les fichiers de cours, extrait des informations de leurs noms, puis fabrique des pages HTML qui permettent de naviguer par domaine et par cours. Certaines pages affichent directement les PDF dans le navigateur.

Le résultat est un ensemble de fichiers HTML dans le sous-répertoire `html` du dossier fourni. Le programme ne démarre pas de serveur web, n'utilise pas de base de données et ne copie pas les documents : les PDF restent à leur emplacement d'origine. Il ne s'agit donc pas, en l'état, d'une application Spring Boot.

## Utilisation

### Prérequis

- Java 25 (le `pom.xml` configure la compilation en source/bytecode Java 25).
- Maven pour compiler et lancer les tests.
- Un dossier de documents dont les noms respectent la convention décrite ci-dessous.

### Lancer la génération

Le point d'entrée est `control.Control.main`. Il attend un argument : le chemin du dossier à parcourir. Dans IntelliJ, lancer cette classe et renseigner comme **Program argument** le chemin du dossier de documents. Un chemin absolu est préférable : les chemins des pages et des PDF sont insérés tels quels dans le HTML.

À chaque lancement, le programme crée `<dossier>/html` s'il n'existe pas, ou vide son contenu s'il existe déjà, puis y génère le site. Attention à ne pas conserver dans ce sous-répertoire des fichiers que l'on souhaite garder.

Pour compiler et exécuter les tests :

```sh
mvn test
```

Le `pom.xml` ne configure pas de paquet exécutable ni de commande Maven dédiée au lancement ; utiliser la configuration IntelliJ ci-dessus ou fournir manuellement le classpath des dépendances pour lancer `control.Control`.

## Parcours fonctionnel

1. `Control` prend le dossier passé en argument et prépare le répertoire de sortie `html`.
2. `CatalogFactory` inspecte uniquement les fichiers directement présents dans ce dossier. Les sous-dossiers ne sont pas parcourus. Seuls les noms commençant par `Cours` sont retenus ; les autres fichiers sont ignorés.
3. Les informations extraites des noms sont regroupées dans un `Catalog`, puis triées.
4. `View` génère une page d'accueil, une page par domaine et une page par cours. Les documents PDF ne sont pas déplacés : les pages les référencent depuis le dossier d'entrée.
5. Le site obtenu est consultable en ouvrant `html/home.html` dans un navigateur compatible avec l'affichage intégré de PDF.

### Convention de nommage des documents

Le parseur suppose une structure de nom proche de :

```text
Cours <numéro de cours>.<code de domaine> - <numéro de fichier> - <sujet>.<extension>
```

Par exemple, `Cours 12.1 - 0 - Les intervalles.pdf` donne le cours 12, le domaine `MELODIE`, le fichier 0 et le sujet `Les intervalles`. Les séparateurs et leur ordre sont significatifs : le code s'appuie sur les espaces, points et tirets pour découper le nom. Le premier point sépare le numéro de cours du code de domaine ; le premier tiret et le tiret suivant délimitent le numéro de fichier ; le sujet est lu jusqu'au point d'extension.

Les noms spéciaux utilisent un préfixe avec une lettre de domaine et un numéro de cours sur un ou deux chiffres : `Cours Axx - ...` pour `ARRANGEMENT` et `Cours Cxx - ...` pour `CONTREPOINT`. Par exemple, `Cours C41 - 5 - Fugue.pdf` est chargé comme cours 41 du domaine `CONTREPOINT`. Les domaines arrangement et contrepoint utilisent le même calcul d'index de catalogue.

Le code de domaine numérique `1` signifie `MELODIE`. Toute autre valeur numérique devient `HARMONIE`. Les noms mal formés ou les valeurs non numériques peuvent interrompre le processus ; il n'y a pas de validation préalable du dossier.

Le numéro de TP est déduit du numéro de fichier, sans être utilisé pour construire les pages :

| Numéro de fichier | Numéro de TP |
|---|---:|
| inférieur à 10 | 0 |
| de 10 à 14 | 1 |
| de 15 à 24 | 2 |
| 25 ou plus | 0 |

### Pages produites

- `home.html` : page d'accueil « Polyphonies », avec des liens vers les quatre domaines.
- `HARMONIE.html`, `CONTREPOINT.html`, `ARRANGEMENT.html` et `MELODIE.html` : listes des cours par domaine.
- `<DOMAINE><numéro>.html` : une page par couple domaine/cours présent dans le catalogue.

La page de domaine choisit une entrée par cours : fichier numéro 0 en priorité, puis numéro 2. Si aucun des deux n'existe, le cours reste listé à partir d'un autre fichier chargé et son titre provisoire est « Titre à déterminer ». Pour `CONTREPOINT`, les titres de repli des cours 41 à 55 sont pris dans `ContrepointConstants`; ils valent tous actuellement « Titre à déterminer » et pourront être remplacés individuellement. Les autres domaines gardent leur libellé de repli générique. La page de cours intègre le fichier numéro 0 à son initialisation, puis ajoute les fichiers numéros 5, 14 et 24 rencontrés ensuite, avec une taille d'affichage de 1200 × 600. En conséquence, un cours sans fichier 0 dont le premier fichier trié est 5, 14 ou 24 n'intègre pas ce premier fichier. Les autres numéros ne sont pas affichés par ce générateur.

Les noms de fichiers des pages de domaine et les liens de la page d'accueil utilisent maintenant les noms d'énumération en majuscules, par exemple `MELODIE.html` et `CONTREPOINT.html`. Les liens vers les documents restent construits à partir du chemin local fourni ; le site n'est donc pas directement portable vers un autre emplacement sans régénération ou adaptation des chemins.

## Paramètres actuellement codés en dur

Les éléments ci-dessous ne sont pas fournis dans un fichier de configuration : ils sont imposés par le code ou par `log4j2.xml`. Ce sont les principaux paramètres à centraliser ou rendre configurables lors d'une évolution.

| Classe / fichier | Valeurs ou règles fixées | Effet |
|---|---|---|
| `control.Control` | Un seul argument `args[0]` ; chemins suffixés par `/`, sous-dossier de sortie `html` | Le chemin source doit être passé au lancement. Le programme ne vérifie pas qu'un argument existe avant d'y accéder. Le répertoire `html` est nettoyé à chaque exécution. |
| `catalog.CatalogFactory` | Préfixes `Cours A` (`ARRANGEMENT`) et `Cours C` (`CONTREPOINT`), format numérique des autres cours ; séparateurs espace, point et tiret ; code de domaine `1` pour `MELODIE` et toute autre valeur pour `HARMONIE` | Définit quels fichiers sont retenus et comment leur nom est découpé en métadonnées. Cette convention est implicite et non configurable. |
| `catalog.CatalogFactory` | Seuils des numéros de fichier : `< 10`, `< 15`, `< 25`, puis valeur 0 | Détermine le numéro de TP enregistré (0, 1 ou 2), même si cette donnée n'est pas utilisée pour la génération HTML actuelle. |
| `catalog.CatalogElement` | Clé de tri `numéro de cours × 100`, décalage `+50` pour `HARMONIE` ; `numéro de cours × 10000` pour `CONTREPOINT`, avec décalage `+5000` pour `ARRANGEMENT` | Fixe le regroupement et l'ordre des entrées avant génération, et distingue contrepoint et arrangement ayant le même numéro. |
| `view.View` | Titre d'accueil `Polyphonies`, domaines générés et ordre de génération | Fixe le contenu de l'accueil et les domaines pris en charge, indépendamment des données d'entrée. |
| `pagebuilder.HomePageBuilder` | Noms `home.html` et `<DOMAINE>.html` ainsi que les libellés de liens | Fixe le nom de l'accueil et les pages de domaines cibles. |
| `pagebuilder.DomainPageBuilder`, `ContrepointConstants` | Noms construits comme `<DOMAINE>.html` et `<DOMAINE><cours>.html` ; priorité du fichier `0`, puis `2`, puis autre fichier avec titre provisoire ; titres CONTREPOINT des cours 41–55 dans une table | Fixe les noms de pages et la sélection du titre d'index. Les valeurs 41–55 sont provisoirement « Titre à déterminer ». |
| `pagebuilder.CoursePageBuilder` | Affichage des numéros de fichier `0`, `5`, `14` et `24` ; dimensions `1200 × 600` ; noms `<DOMAINE><cours>.html` | Fixe quels documents sont intégrés aux pages de cours, leur taille et le format du nom de la page. |
| `utils.html.UtilsHtml` | Élément HTML `<embed>` et type MIME `application/pdf` | Fixe le mécanisme de présentation des documents PDF. |
| `view.DocumentHTML` | Langue `fr`, déclaration de charset `utf-8`, structure HTML et mode d'écriture du fichier | Fixe le squelette des pages. La déclaration annonce UTF-8, mais `FileWriter` utilise le charset par défaut de la machine ; le contenu effectivement écrit peut donc ne pas être en UTF-8. |
| `src/main/resources/log4j2.xml` | Niveau racine `info`, sortie console et fichier `logs/ExcelUtils.log`, formats de journal | Fixe le niveau et les destinations des journaux ; le nom `ExcelUtils.log` ne correspond pas au nom PolyHTML. |

## Organisation technique

Le code est organisé en petits packages sous `src/main/java` :

| Package / classe | Rôle |
|---|---|
| `control.Control` | Point d'entrée ; initialise les chemins, nettoie la sortie, lance l'indexation et la génération. |
| `catalog.CatalogFactory` | Filtre les fichiers et extrait leurs métadonnées depuis leurs noms. |
| `catalog.Catalog`, `CatalogElement`, `Domain` | Modèle en mémoire du catalogue, de ses entrées et des domaines HARMONIE, CONTREPOINT, ARRANGEMENT et MELODIE. |
| `view.View` | Ordonne les générations de la page d'accueil, des pages de domaine puis des pages de cours. |
| `pagebuilder.*` | Stratégies de construction HTML : accueil, domaine ou cours. `BuildPageContext` délègue à la stratégie active. |
| `view.DocumentHTML` | Assemble l'en-tête et le corps d'un document HTML puis l'écrit sur disque. |
| `utils.html.UtilsHtml` | Produit le fragment `<embed>` utilisé pour afficher un PDF. |

`CatalogElement` calcule une clé de tri à partir du numéro de cours, du domaine et du numéro de fichier : `cours × 100`, avec 50 ajouté pour `HARMONIE`, puis le numéro de fichier. Ce tri permet de regrouper les entrées pour la génération des pages ; ce n'est pas un ordre alphabétique des sujets.

Le projet utilise Maven (`org.heyner:PolyHTML:1.0-SNAPSHOT`), JUnit Jupiter 5.10.0 pour les tests, Log4j 2.20.0 pour les journaux et Apache Commons IO 2.15.1 pour vider le répertoire de sortie. La configuration Log4j se trouve dans `src/main/resources/log4j2.xml`.

## État des tests et limites connues

Le seul test présent, `src/test/java/catalog/CatalogTest.java`, vérifie l'ajout et la lecture d'entrées du catalogue. Il ne couvre ni l'interprétation des noms de fichiers, ni la génération HTML, ni l'ouverture des PDF.

Quelques points à garder en tête avant toute évolution :

- le format des noms est interprété par découpage de chaînes, sans parseur ni messages de validation utilisateur ;
- le parcours est limité au premier niveau du dossier ;
- les chemins locaux sont écrits directement dans les liens et les éléments PDF ; les documents ne sont pas copiés avec le site ;
- les noms de domaine dans les sorties et les liens de l'accueil diffèrent par la casse ;
- les fragments de lien générés pour l'accueil et les pages de domaine omettent le `>` de fermeture de la balise ouvrante `<a>` avant leur contenu ;
- les pages sont construites par concaténation de chaînes HTML et les sujets ne sont pas échappés ;
- certaines hypothèses sont fixes dans le code, notamment les numéros de fichiers à afficher et un tableau de cours de taille 1000 dans la liste des domaines.

Pour une reprise, les classes `CatalogFactory`, `DomainPageBuilder` et `CoursePageBuilder` sont les endroits principaux où examiner respectivement la convention d'entrée, les règles de navigation et le contenu des pages de cours.
