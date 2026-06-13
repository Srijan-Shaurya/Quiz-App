#!/bin/bash
# Compile and run the Quiz Game application

set -e
PROJECT_DIR="$(cd "$(dirname "$0")" && pwd)"
SRC_DIR="$PROJECT_DIR/src"
OUT_DIR="$PROJECT_DIR/out"
DATA_DIR="$PROJECT_DIR/data"

mkdir -p "$OUT_DIR" "$DATA_DIR"

echo "Compiling Quiz Game..."
find "$SRC_DIR" -name "*.java" > "$OUT_DIR/sources.txt"
javac -d "$OUT_DIR" @"$OUT_DIR/sources.txt"

echo "Starting Quiz Game..."
echo ""
java -cp "$OUT_DIR" com.quizgame.Main
