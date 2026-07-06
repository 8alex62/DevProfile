# Profil développeur Compose

## Description

Cette application Android affiche une fiche « Profil développeur » réalisée entièrement
avec Jetpack Compose. L'écran présente le nom, le rôle, une courte description, une liste
de compétences, une information de disponibilité cliquable et un bouton « Contacter ».
L'interface est découpée en petits composables réutilisables qui reçoivent leurs données
en paramètres, ce qui permet d'afficher plusieurs profils différents avec le même code
(démontré par les deux previews).

## Notions utilisées

- fonctions composables (`@Composable`) ;
- paramètres (données passées aux composables) ;
- callbacks (`onClick: () -> Unit`) ;
- `Modifier` et chaînage de modifiers ;
- padding externe / padding interne ;
- composants réutilisables ;
- previews (`@Preview`, deux variantes de profil) ;
- accessibilité de base (`semantics`, `contentDescription`, `Role.Button`) ;
- `Scaffold` et `innerPadding` dans `MainActivity`.

## Explication courte

**1. Quels composables avez-vous créés ?**
`ProfileScreen`, `ProfileCard`, `ProfileHeader`, `SkillList`, `SkillItem`,
`AvailabilityInfo` et `ContactButton` (7 composables, dont 6 paramétrés).

**2. Quel composable représente l'écran principal ?**
`ProfileScreen`. C'est lui que `MainActivity` affiche dans le `Scaffold`, et c'est lui
qui fournit les données du profil à `ProfileCard`.

**3. Où utilisez-vous un padding externe ?**
Dans `ProfileScreen` : la fiche est placée avec `ProfileCard(modifier = Modifier.padding(16.dp))`.
C'est le **parent** qui décide de la position de la fiche dans l'écran. Le `innerPadding`
du `Scaffold` transmis à `ProfileScreen` joue le même rôle au niveau de l'activité.

**4. Où utilisez-vous un padding interne ?**
Dans `ProfileCard` : la `Column` à l'intérieur de la `Surface` utilise
`Modifier.padding(16.dp)` pour espacer son **propre contenu** des bords de la fiche.
Autre exemple : le `padding(8.dp)` à la fin de la chaîne de `AvailabilityInfo`.

**5. Quel composant reçoit un callback ?**
`ContactButton` et `AvailabilityInfo` reçoivent `onClick: () -> Unit`. `ProfileCard`
reçoit `onContactClick` et le transmet. Le composant **signale l'événement** au parent,
il ne décide d'aucune logique applicative.

**6. Quelle information d'accessibilité avez-vous ajoutée ?**
Sur la zone cliquable personnalisée `AvailabilityInfo` :
`semantics { role = Role.Button; contentDescription = ... }`. Un lecteur d'écran annonce
ainsi que la zone est un bouton et décrit clairement l'action, alors qu'un simple `Text`
cliquable serait incompréhensible. Le `Button` Material, lui, est déjà explicite : il
expose nativement son rôle de bouton et son libellé aux outils d'accessibilité.

**7. Pourquoi vos composants peuvent-ils être considérés comme réutilisables ?**
Ils n'affichent aucune donnée figée : nom, rôle, description, compétences, disponibilité,
texte du bouton et callback sont passés en paramètres. Chacun accepte aussi un
`modifier: Modifier = Modifier`, ce qui laisse le parent décider du placement externe.
La preuve : les deux previews affichent deux profils totalement différents
(junior disponible / full-stack indisponible) avec exactement les mêmes composables.

## Aperçu

![Aperçu de la fiche profil](screenshot.png)

## Previews

Le fichier `app/src/main/java/com/example/devprofile/Profile.kt` contient deux previews :

- **Profil Android junior** : profil disponible, 3 compétences ;
- **Profil full-stack indisponible** : autre personne, 5 compétences, disponibilité différente.
