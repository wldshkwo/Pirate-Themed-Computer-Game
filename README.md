# Pirate-Themed Computer Game

A two-player, turn-based combat game played on a map of hexagonal tiles. Each match takes place on a randomly generated island. Players spend their starting cash on units, move across the island, and fight until one side has no units left.

Written in Java with a JavaFX interface. Game history and saved games are stored in a local SQLite database through JDBC.

> Note: the source code uses the internal name `FooFighters` (for example `FooFighters.java` and `PlayFooFighters.java`). It is the same project.

<!-- Add a screenshot or GIF here: ![Gameplay](images/screenshot.png) -->

## How to Play

**Goal:** eliminate every enemy unit.

**Setup:** before a match you choose the map settings:

| Setting | Options |
|---|---|
| Map size | Radius of 5 to 10 tiles |
| Fragmentation | Higher values generate more random empty spots, which breaks up the island |

Each player starts with an amount of cash and spends it on units. Players then alternate turns, moving and attacking with their units.

### Units

| Unit | Cost | Movement range | Starting health | Combat strength | Attack range |
|---|---|---|---|---|---|
| Cavalry | 5 coins | 3 tiles | 15 hearts | 4 | 1 tile |
| Melee | 3 coins | 2 tiles | 10 hearts | 4 | 1 tile |
| Ranged | 4 coins | 2 tiles | 10 hearts | 3 | 2 tiles |

### Combat rules

- Melee and cavalry units move onto the tile of an enemy unit they defeat.
- A ranged unit stays where it is after it defeats an enemy.
- The game ends when one player has no units remaining.

## Features

- Hexagonal tile map using cube coordinates, with island generation and adjustable size and fragmentation
- Object-oriented design: players, units (Melee, Ranged, Cavalry), maps, and map tiles are modeled as classes
- Game loop, turn and state management, input handling, and movement and combat rules written in Java
- Save and load: game state is serialized to JSON and stored in SQLite
- Game history (players, turn counts, winners) stored in SQLite and retrieved with SQL queries

## Requirements

- JDK 21 or newer (`java -version` and `javac -version` should both work)
- JavaFX SDK 21 or newer, from [gluonhq.com/products/javafx](https://gluonhq.com/products/javafx/). Choose the SDK build for your operating system.
- Two library jars, included in `lib/`:
  - `json-20250107.jar`
  - `sqlite-jdbc-3.49.1.0.jar`

No database setup is needed. The game creates its SQLite database and tables automatically in `gamedata/`.

## Build and Run

From the project root (the folder containing `src/`, `images/`, and `gamedata/`):

```bash
# Point this at the lib folder of your JavaFX SDK
export PATH_TO_FX=/path/to/javafx-sdk-21/lib

# Compile into bin/
mkdir -p bin
javac -d bin --module-path $PATH_TO_FX \
  --add-modules javafx.controls,javafx.graphics,javafx.base,javafx.fxml \
  -cp "lib/json-20250107.jar:lib/sqlite-jdbc-3.49.1.0.jar" \
  $(find src -name "*.java")

# Run
java --module-path $PATH_TO_FX \
  --add-modules javafx.controls,javafx.graphics,javafx.base,javafx.fxml \
  -cp "bin:lib/json-20250107.jar:lib/sqlite-jdbc-3.49.1.0.jar" \
  game.PlayFooFighters
```

On macOS, if a downloaded JavaFX library is blocked, run
`xattr -dr com.apple.quarantine /path/to/javafx-sdk-21` once.

**Important:** compile into `bin/` at the project root. The game loads `images/` and `gamedata/` relative to the folder containing the compiled code, so those folders must sit next to `bin/`.

## Project Structure

```
src/
  game/     Game loop, scenes, movement, save/load, database access
  Player/   Player model
  Unit/     Unit base class and Melee, Ranged, Cavalry
  map/      Hex map and hex tile
images/     Sprite sheets and textures
gamedata/   SQLite database (created on first run)
lib/        json and sqlite-jdbc jars
```
