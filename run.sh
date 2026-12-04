#!/bin/sh
# Compiles the game into out/ and starts it. Run from anywhere: ./run.sh

# Always work from the repo root, wherever the script is called from.
cd "$(dirname "$0")" || exit 1

javac -d out src/org/uob/a2/*.java src/org/uob/a2/commands/*.java src/org/uob/a2/gameobjects/*.java src/org/uob/a2/parser/*.java src/org/uob/a2/utils/*.java

java -cp out org.uob.a2.Game
