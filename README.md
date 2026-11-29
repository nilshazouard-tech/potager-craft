# PotagerCraft 🥕🍲

Mod Fabric **côté serveur uniquement** pour **Minecraft Java 1.21.11** : les joueurs se connectent en client vanilla, **sans rien installer** dans leur dossier `mods`.

## Contenu

- **10 légumes cultivables** : tomate, oignon, aubergine, courgette, poireau, radis blanc, chou, piment fort, patate douce, asperge (avec leurs graines)
- **3 fromages** : fromage frais (lait), fromage affiné (3 frais cuits longtemps), Bleu du potager (affiné + champignon rouge)
- **Pâte** : craftée avec 5 blé
- **La Marmitte** : bloc de cuisson crafté avec une table de craft entourée de 8 lingots de fer. Interaction **au clic droit, sans interface** : insérer 3 ingrédients + combustible, puis clic droit pour récupérer le plat
- **20 plats cuisinés** avec effets (régénération, force, vitesse, absorption…)

## Installation serveur

1. Serveur Fabric Loader ≥ 0.20.1 + Fabric API pour Minecraft 1.21.11, Java 21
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
