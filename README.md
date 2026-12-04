# 🍽️ À table ! — Planificateur de repas familial

Une application web **en un seul fichier** (`index.html`) pour planifier les repas de la semaine en famille.
Elle fonctionne **hors ligne**, sans compte ni serveur : tes données restent dans ton navigateur.

## Ce qu'elle fait

- **Ma semaine** : composition automatique des repas (petit-déjeuner, déjeuner, dîner, collation), recette visible directement dans le planning.
- **Mes stocks** : frigo, congélateur et placard, avec dates de péremption. Les produits à consommer vite sont utilisés en priorité.
- **Courses** : liste automatique de ce qui manque, au choix « en magasin » ou « en ligne ».
- **Famille** : un profil par personne (âge, poids, objectif calorique, végétarien, sans porc, exclusions). Menus pour toute la famille ou pour une seule personne.
- **Programme minceur** : objectif de calories par jour modifiable, avec progression sur plusieurs semaines (adultes uniquement).
- **Recettes** : 95 recettes avec minuteurs d'étapes — cuisine française et de brasserie (bœuf bourguignon, choucroute, tartiflette…), italienne, méditerranéenne, mexicaine, indienne, maghrébine, japonaise, chinoise, thaïlandaise, coréenne, indonésienne… dont 22 au porc.
- **Filtres** : française, traditionnelle, brasserie, du monde, facile, rapide, pas chère.

## Utilisation

**Démo en ligne : https://sebus066.github.io/planificateur-repas/**

Ou ouvre simplement `index.html` dans un navigateur (Chrome, Firefox, Safari, Edge), sur ordinateur, tablette ou téléphone.

1. Va dans **Famille et réglages** et crée les profils.
2. Renseigne tes **stocks**.
3. Clique sur **Composer ma semaine**.
4. Consulte la liste de **courses**.

Au premier lancement, des données d'exemple (stocks et famille) sont chargées pour tester : modifie-les ou supprime-les.

## Données

Tout est enregistré dans le `localStorage` du navigateur (clé `chefplanner.v3`). Les données ne quittent jamais l'appareil. Elles sont propres à chaque navigateur et à chaque adresse d'ouverture.

## Remarques

- Les recettes sont des adaptations originales ; les calories sont des estimations indicatives.
- Cet outil ne remplace pas l'avis d'un professionnel de santé.
- Pas de lien avec le Thermomix ou Cookidoo (aucune API publique).
