# Text-Based Game

A text adventure written in Java. The game world is not hard-coded: the program reads a plain text file (`data/game.txt`) and builds the rooms, items, containers, exits and fighters from it. Change the file and you get a different game.

Written by hand as university coursework (Object-Oriented Programming, 2024). It taught me a lot about inheritance, object-oriented design and using git properly.

## The story

You are a special agent in a high-tech facility that simulates a criminal's life so you can track them. You follow an escaped bot fighter through a chain of rooms (a child's bedroom, a classroom, a prison cell, the sewers, the docks and more), collecting items, building a fighting robot and its controller, and finally entering the ring to fight.

## Status

Fully playable from the first room to the end.

## Running it

You need a JDK, version 17 or newer.

Run it from the repo root (`run.sh` does this for you):

```sh
./run.sh
```

That compiles everything into `out/` and starts the game. The game file is read from `data/game.txt`.

## Commands

| Command | What it does |
| --- | --- |
| `look room` | Describe the current room and what you can see in it |
| `look exit` | List the visible exits |
| `look features` | List the features (containers, conveyor belts, etc.) |
| `look <name>` | Describe an item, equipment or feature |
| `get <name>` | Pick something up (+10 score) |
| `drop <name>` | Drop something from your inventory |
| `use <equipment> on <target>` | Use equipment on a room, feature or container |
| `combine <item> <item>` | Combine two items into a new one |
| `move <exit name>` | Go through an exit (+10 score) |
| `status inventory` / `player` / `map` / `score` / `<name>` | Show information about yourself or an object |
| `help` / `help <command>` | Show help |
| `quit` | End the game |

## Project layout

```
.
├── data/game.txt            The game world (rooms, items, exits, ...)
├── run.sh                   Compile and run
└── src/textadventure/
    ├── Game.java            Entry point and main game loop
    ├── parser/              Turns what you type into a Command
    │   ├── Tokeniser.java   Splits input into tokens (USE, GET, VAR, ...)
    │   ├── Parser.java      Turns tokens into a Command object
    │   └── Token*.java
    ├── commands/            One class per command (Get, Use, Move, Look, ...)
    ├── gameobjects/         The world: Room, Item, Equipment, Exit, Player, Fight, ...
    └── utils/
        └── GameStateFileParser.java   Reads data/game.txt into a GameState
```

How a turn works: `Game` reads a line, the `Tokeniser` splits it into tokens, the `Parser` builds a `Command`, and the command's `execute(gameState)` changes the world and returns the text to print.

## The game file format

Every line is `type:comma,separated,values`. Indented lines belong to the most recent `room:` line. Text after a second `:` is ignored and descriptions cannot contain commas.

| Line | Fields |
| --- | --- |
| `player:` | `name` |
| `map:` | `id of the starting room` |
| `intro:` | text shown at the start; `!` starts a new line |
| `room:` | `id, name, description, hidden` |
| `item:` | `id, name, description, hidden` and optionally `combinable, partner id, result id` |
| `equipment:` | `id, name, description, hidden, action, target id, result id, message` |
| `container:` / `feature:` | `id, name, description, hidden` |
| `exit:` | `id, name, description, id of the room it leads to, hidden` |
| `fighter:` | `id, name, description, hidden` |

Equipment `action` is one of `open` (reveals the result object), `reveal` (reveals everything in the room) or `fight` (starts the bot fight).

<details>
<summary>Walkthrough (spoilers)</summary>

```
get pendant
use pendant on welcomeroom
move welcomeportal
get key
get redbutton
use key on drawers
get joystick
use redbutton on childsbedroom
move bedroomportal
get antenna
combine joystick antenna
move classroomportal
move cantineportal
move cellportal
move sewerportal
get guitar
use guitar on street
get cash
move streetportal
get finger
use finger on container
get robotbody
move docksportal
get circuit
combine robotbody circuit
move warehouseportal
combine robot controller     (must be done in the ring)
get button
use button on ring           (pick tank, assassin or warrior, then type heavy or light)
move finalexit
```

Left something behind? `move backportal` returns to the previous room.

</details>
