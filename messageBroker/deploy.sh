#!/bin/bash

set -e

BUILD_DIR="build"
SRC_DIR="src"

echo "Nettoyage..."
rm -rf "$BUILD_DIR"

echo "Création du dossier de compilation..."
mkdir -p "$BUILD_DIR"

echo "Recherche des fichiers Java..."
find "$SRC_DIR" -name "*.java" > sources.txt

echo "Compilation des fichiers Java..."
javac -parameters -cp "lib/*" -d "$BUILD_DIR" @sources.txt

rm sources.txt

echo "Compilation terminée !"

echo "Lancement du programme..."
java -cp "$BUILD_DIR:lib/*" Main

echo "Programme terminé."