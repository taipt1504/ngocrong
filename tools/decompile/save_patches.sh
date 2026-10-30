#!/usr/bin/env bash
# Rewrite tools/decompile/patches/*.patch from the committed src/*/java: the difference between a plain regen
# (PATCHES=0) and the sources. Run after committing hand edits to src/dragonboy252/java or src/taipt-emulator/java.
set -euo pipefail

ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
SRC="src/dragonboy252/java src/taipt-emulator/java"
cd "$ROOT"
if ! git diff --quiet HEAD -- $SRC || [ -n "$(git ls-files --others --exclude-standard -- $SRC)" ]; then
  echo "commit or stash the changes in $SRC first" >&2
  exit 1
fi
WORK="$(mktemp -d)"
PATCHES=0 WORK="$WORK/game" bash tools/decompile/regen_dragonboy.sh
PATCHES=0 WORK="$WORK/emulator" bash tools/decompile/regen_emulator.sh
git add -A -- $SRC
git diff --cached -R -- src/dragonboy252/java > tools/decompile/patches/game.patch
git diff --cached -R -- src/taipt-emulator/java > tools/decompile/patches/emulator.patch
git reset -q -- $SRC
git checkout -- $SRC
git clean -fdq -- $SRC
rm -rf "$WORK"
echo "wrote tools/decompile/patches/game.patch and emulator.patch"
