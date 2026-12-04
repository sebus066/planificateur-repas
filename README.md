<p align="center"><img src="docs/banner.svg" alt="À table ! — le planificateur de repas de toute la famille" width="100%"></p>

<p align="center">
<img alt="Hors ligne" src="https://img.shields.io/badge/fonctionne-hors%20ligne-e8582b">
<img alt="Fichier unique" src="https://img.shields.io/badge/un%20seul-fichier%20HTML-f4a03a">
<img alt="Recettes" src="https://img.shields.io/badge/recettes-95-2e9e5b">
<img alt="Sans compte" src="https://img.shields.io/badge/sans-compte%20ni%20pub-555">
</p>

<p align="center"><b>Compose ta semaine en un clic, cuisine avec ce que tu as déjà, et ne fais les courses que de ce qui manque.</b></p>

## Aperçu

| Ma semaine | Courses |
|---|---|
| ![Planning](docs/plan.png) | ![Courses](docs/shop.png) |
| **Mes stocks** | **Recettes** |
| ![Stocks](docs/stock.png) | ![Recettes](docs/recipes.png) |

<p align="center"><img src="docs/fam.png" alt="Profils de la famille" width="70%"></p>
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
