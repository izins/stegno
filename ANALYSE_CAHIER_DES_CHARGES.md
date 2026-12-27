# Analyse des manques importants

## Ce qui est deja realise

- Interface CLI avec `-h`, `-d`, `-f`, `-s` et `-e`.
- Interface graphique Swing avec choix d'un dossier, galerie d'images et actions.
- Extraction de certaines metadonnees EXIF avec `metadata-extractor`.
- Parcours recursif des sous-dossiers.
- Disimulation et extraction d'un texte ASCII dans des images PNG avec canal alpha.
- Persistance de l'historique des images modifiees dans `history.txt`.
- Generation de deux JAR CLI et GUI.

## Manques reels par rapport au cahier des charges

### 1. Verification du format PNG/JPEG

Le scanner accepte les fichiers principalement selon leur extension (`.png`, `.jpg`, `.jpeg`). Il ne verifie pas assez clairement que le contenu du fichier correspond reellement au format annonce.

Il faut ajouter une verification du type MIME ou du contenu reel avant d'integrer un fichier dans la liste.

### 2. Stenographie incomplete

L'implementation actuelle:

- utilise uniquement le canal alpha ;
- utilise une signature `ZZZ` suivie d'un octet de mode et de la longueur ;
- ne fournit pas les marqueurs `ZYXBEGIN` et `ZYXEND` ;
- ne prend pas en compte les quatre composantes RGBA.

Le cahier des charges demande clairement un stockage utilisant les deux bits faibles de chaque composante RGBA.

Le format actuel peut etre conserve seulement si il est accepte comme variante documentee avec une longueur. Dans ce cas, il faut documenter clairement sa construction, son insertion et son recuperation.

Si le projet reste avec le format actuel, les deux principales corrections sont:

- utiliser RGBA au lieu du seul canal alpha ;
- remplacer ou documenter formellement la signature `ZZZ` a la place de `ZYXBEGIN` / `ZYXEND`.

Le booleen `encrypted` existe dans le code, mais aucun chiffrement reel n'est implemente. Cette option ne correspond donc pas a une fonctionnalite finie.

### 3. Informations de la GUI incompl

La GUI realise l'essentiel, mais les cartes n'affichent pas toutes les informations demandees:

- taille du fichier ;
- type PNG/JPEG ;
- date de modification ;
- dimensions ;
- presence de l'alpha ;
- principales metadonnees organisees dans une vue claire.

Les informations peuvent etre obtenues par les classes deja presentes. Il faut les afficher directement.

### 4. Livrables absents

Les fichiers suivants ne sont pas presents dans le projet:

- rapport DOCX ou ODT ;
- version PDF du rapport ;
- Javadoc ;
- diagramme de cas d'utilisation ;
- diagramme de classes UML ;
- diagramme de GANTT ;
- video de demonstration ;
- diaporama de soutenance ;
- PDF du diaporama ;
- declarations d'utilisation de l'IA generative ;
- archive ZIP finale ;
- dossier final au nom des deux membres.

Ces elements sont des livrables obligatoires ou fortement associes a la remise, pas des details techniques optionnels.

### 5. Convention de nommage

Le cahier des charges demande que les variables soient prefixees par leur type:

- `int_`;
- `float_`;
- `double_`;
- `long_`;
- `bool_`;
- `str_`.

Cette convention n'est pas appliquee dans tout le code. Les principaux fichiers concernes sont `Main.java`, `InterfaceGraphique.java`, `ImageInfo.java`, `MetadataInfo.java` et les classes de steganographie.

### 6. Java SE 25

Les JAR sont actuellement compiles en `class file 65.0`, soit pour Java 21. Ils ont ete testes dans l'environnement disponible avec Java 17 et ne demarrent pas.

Il faut:

- recompilation en Java SE 25 ;
- verification du lancement des JAR avec Java 25 ;
- fourniture des bibliotheques metadata-extractor et xmpcore avec le projet.

### 7. Cas importants a tester

- fichier avec une mauvaise extension ;
- image corrompue ;
- dossier inexistant ;
- image sans canal alpha ;
- image PNG/JPEG sans EXIF ;
- message trop long ;
- image sans message cache ;
- chemin contenant des espaces ;
- lancement sans argument ;
- option inconnue.

## Priorites avant la remise

1. Corriger l'implementation RGBA ou documenter clairement la variante retenue.
2. Ajouter les verifications essentielles des fichiers PNG/JPEG.
3. Completer les informations affichees dans la GUI.
4. Appliquer la convention de nommage du cahier des charges.
5. Recompiler les JAR avec Java SE 25 et inclure les dependances.
6. Preparer les livrables academiques: rapport, PDF, Javadoc, Gantt, diagrammes, video, soutenance et declaration IA.
7. Creer l'archive ZIP finale.

## Niveau global

Le projet realise les principales fonctions du programme: extraction, parcours, CLI, GUI, stenographie et historique. Les manques importants concernent surtout:

- la conformite exacte de la stenographie ;
- la verification des formats ;
- les informations GUI ;
- les livrables academiques ;
- la compatibilite finale des JAR.

Le projet ne necessite pas d'etre parfait pour fonctionner, mais ces points doivent etre regles avant la remise.
