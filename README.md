# PotagerCraft 🥕🍲

Mod Fabric **côté serveur uniquement** pour **Minecraft Java 26.3** : les joueurs se connectent en client vanilla, **sans rien installer** dans leur dossier `mods`.

## Contenu

- **10 légumes cultivables** : tomate, oignon, aubergine, courgette, poireau, radis blanc, chou, piment fort, patate douce, asperge (avec leurs graines)
- **3 fromages** : fromage frais (lait), fromage affiné (3 frais cuits longtemps), Bleu du potager (affiné + champignon rouge)
- **Pâte** : craftée avec 5 blé
- **La Marmitte** : bloc de cuisson crafté avec une table de craft entourée de 8 lingots de fer. Interaction **au clic droit, sans interface** : insérer 3 ingrédients + combustible, puis clic droit pour récupérer le plat
- **20 plats cuisinés** avec effets (régénération, force, vitesse, absorption…)

## Installation serveur

1. Serveur Fabric Loader ≥ 0.20.1 + Fabric API pour Minecraft 26.3, Java 25
2. Déposer `potagercraft-x.x.x.jar` dans le dossier `mods/` du **serveur**
3. `server.properties` :
   ```properties
   resource-pack=<URL du zip du dossier resourcepack/>
   require-resource-pack=true
   ```

## Build

```bash
./gradlew build   # jar dans build/libs/
```

Le workflow GitHub Actions (`.github/workflows/build.yml`) compile automatiquement le jar à chaque push (artifact `potagercraft-<sha>`).

## Structure

```
src/main/java/fr/nilshazouard/potagercraft/   # logique du mod (serveur)
src/main/resources/assets/potagercraft/       # assets embarqués dans le jar
resourcepack/                                  # pack de ressources à servir aux clients
tools/gen_assets.py                            # génération des textures et modèles
```

## État du projet

- [x] Squelette du mod (items, effets, bloc Marmitte, cuisson, onglet créatif)
- [x] Textures 16×16 + modèles + pack de ressources
- [x] Langues FR / EN
- [x] Workflow de build CI
- [ ] Cultures plantables (phase 2)
- [ ] Trades villageois + loot (phase 2)
- [ ] Modèle 3D BlockDisplay de la Marmitte (phase 2)

## Téléchargements (prêts à l'emploi)

Les fichiers compilés sont committés dans [`dist/`](dist/) :

| Fichier | Usage | Lien direct |
|---|---|---|
| `potagercraft-0.1.1.jar` | Mod pour le **serveur** (dossier `mods/`) | [Télécharger](https://github.com/nilshazouard-tech/potager-craft/raw/main/dist/potagercraft-0.1.1.jar) |
| `potagercraft-pack.zip` | Pack de ressources (servi automatiquement aux joueurs) | [Télécharger](https://github.com/nilshazouard-tech/potager-craft/raw/main/dist/potagercraft-pack.zip) |

> Tant que la PR #1 n'est pas fusionnée, remplacez `main` par `vibe/potagercraft-squelette-d60521` dans les liens.

## Installation serveur (pas à pas)

1. **Java 25** : installez [Adoptium Temurin 25](https://adoptium.net/temurin/releases/?version=25) (requis par MC 26.3)
2. **Fabric Loader** : téléchargez l'installeur serveur sur [fabricmc.net/use/server](https://fabricmc.net/use/server/) et lancez-le pour Minecraft 26.3
3. **Fabric API** : téléchargez `0.167.0+26.3` sur [modrinth.com/mod/fabric-api](https://modrinth.com/mod/fabric-api/versions) → dossier `mods/`
4. **PotagerCraft** : téléchargez `potagercraft-0.1.1.jar` (lien ci-dessus) → dossier `mods/`
5. **Pack de ressources** : dans `server.properties` :
   ```properties
   require-resource-pack=true
   resource-pack=https://github.com/nilshazouard-tech/potager-craft/raw/main/dist/potagercraft-pack.zip
   ```

Les joueurs n'installent **rien** : le pack est forcé à la connexion.

## Craft de la Marmitte

Table de craft entourée de 8 lingots de fer. Clic droit sur la Marmitte posée :
- Emplacements 1–3 : ingrédients de la recette
- Emplacement 4 : combustible (charbon, bûches, planches…)
- Emplacement 5 : résultat (clic droit pour récupérer)
- Cuisson : 5 secondes

## Tester en solo

Le mod fonctionne aussi en solo (v0.1.1+) : mettez `potagercraft-0.1.1.jar` + Fabric API dans le dossier `mods/` de votre jeu, lancez Fabric 26.3, et créez un monde en créatif. Les textures custom sont embarquées dans le jar : aucun pack à installer.
