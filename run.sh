#!/bin/sh
# Compiles the game into out/ and starts it. Run from anywhere: ./run.sh

# Always work from the repo root, wherever the script is called from.
cd "$(dirname "$0")" || exit 1

javac -d out src/textadventure/*.java src/textadventure/commands/*.java src/textadventure/gameobjects/*.java src/textadventure/parser/*.java src/textadventure/utils/*.java

java -cp out textadventure.Game
