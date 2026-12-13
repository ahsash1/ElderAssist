#!/usr/bin/env bash
# Builds the shared Kotlin engine for the browser and assembles the static demo site in
# webDemo/dist (what GitHub Pages serves). Run from the repo root: bash webDemo/build.sh
set -euo pipefail
cd "$(dirname "$0")/.."
# CompileSync needs no npm install, unlike the full browser distribution task.
./gradlew --no-daemon -q :shared:jsProductionLibraryCompileSync
OUT=webDemo/dist
rm -rf "$OUT" && mkdir -p "$OUT/engine"
SRC=shared/build/compileSync/js/main/productionLibrary/kotlin
cp "$SRC"/*.mjs "$OUT/engine/"
cp webDemo/index.html webDemo/style.css webDemo/app.js "$OUT/"
[ -f webDemo/favicon.svg ] && cp webDemo/favicon.svg "$OUT/"
echo "Built $OUT from $SRC"
