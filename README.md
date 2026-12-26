# Beach Day (Fabric, Minecraft 1.21.1)

Adds crabs, seagulls, seals, and beach items.

## Build it on your PC
1. Install **JDK 21** (for example Temurin 21 from adoptium.net).
2. Open a terminal in this folder.
3. Windows: `.\gradlew.bat build`   Mac/Linux: `chmod +x gradlew && ./gradlew build`
   The first run downloads Minecraft and takes several minutes.
4. Your mod is `build/libs/beach-day-1.1.0.jar` (not the `-sources` one, if there is one).

To try it straight away, run `gradlew runClient` instead of `build`.

## Or build it on GitHub
Push this folder to a GitHub repository. The Actions tab builds it and offers the jar as a download.

## Install it
Install Fabric Loader for 1.21.1, then put the jar **and Fabric API for 1.21.1** in `.minecraft/mods`.

## Recipes
| Item | Recipe |
|---|---|
| Ice Pop x2 | ice, melon slice, sugar, stick |
| Tropical Drink | glass bottle, melon slice, sweet berries, sugar |
| Sunscreen | glass bottle, dried kelp, honeycomb, seashell |
| Beach Ball | white, red and blue wool, slimeball |
| Sandcastle | seashell above the middle of a row of 3 sand |
| Bone Meal x2 | seashell |
| Cooked Crab Leg | crab leg in a furnace, smoker or campfire |

## More mobs
The mod raises how many mobs can spawn. Change it in `config/beachday.json` (made the first time you play), where 1.0 is normal and 4.0 is the most allowed.

| Command (needs cheats) | What it does |
|---|---|
| `/beachday mobs` | Shows the current limits |
| `/beachday mobs set 2` | Sets every kind of mob to 2 times normal |
| `/beachday mobs off` / `on` | Turns the extra mobs off or on |
| `/beachday mobs reload` | Reads `beachday.json` again after you edit it |

Lag protection lowers the limits by itself while the game is struggling. Villagers, golems, bosses and mobs from spawners don't use these limits.

## Where to change things
| To change | Open |
|---|---|
| Food and item stats | `src/main/java/com/example/beachday/ModItems.java` |
| How common animals are | `ModEntities.java` |
| Animal behavior and health | `entity/Crab.java`, `Seagull.java`, `Seal.java` |
| Drops and recipes | `src/main/resources/data/beachday/` |
| Textures | `src/main/resources/assets/beachday/textures/` |
